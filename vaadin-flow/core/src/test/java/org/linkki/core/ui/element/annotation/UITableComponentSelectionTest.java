package org.linkki.core.ui.element.annotation;

import static com.github.mvysny.kaributesting.v10.LocatorJ._get;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.linkki.core.binding.BindingContext;
import org.linkki.core.ui.creation.VaadinUiCreator;
import org.linkki.core.ui.layout.annotation.UISection;
import org.linkki.core.ui.test.KaribuUIExtension;

import com.github.mvysny.kaributesting.v10.GridKt;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.grid.GridMultiSelectionModel;
import com.vaadin.flow.component.grid.GridNoneSelectionModel;
import com.vaadin.flow.component.grid.GridSingleSelectionModel;

@ExtendWith(KaribuUIExtension.class)
class UITableComponentSelectionTest {

    private final BindingContext bindingContext = new BindingContext();

    @Test
    void testSelectionMode_DefaultIsNone() {
        var grid = createGrid(new NoSelectionPmo());

        assertThat(grid.getSelectionModel()).isInstanceOf(GridNoneSelectionModel.class);
    }

    @Test
    void testSelectionMode_Single() {
        var grid = createGrid(new SingleSelectionPmo());

        assertThat(grid.getSelectionModel()).isInstanceOf(GridSingleSelectionModel.class);
    }

    @Test
    void testSelectionMode_Multi() {
        var grid = createGrid(new MultiSelectionPmo());

        assertThat(grid.getSelectionModel()).isInstanceOf(GridMultiSelectionModel.class);
    }

    @Test
    void testSelection_Single_SelectionOfUserIsPassedToPmo() {
        var pmo = new SingleSelectionPmo();
        var grid = createGrid(pmo);

        GridKt._selectRow(grid, 1);

        assertThat(pmo.selection).isNotNull();
        assertThat(pmo.selection.getTitle()).isEqualTo("B");
    }

    @Test
    void testDoubleClick_Single_PmoMethodIsCalled() {
        var pmo = new SingleSelectionPmo();
        var grid = createGrid(pmo);

        GridKt._doubleClickItem(grid, 1);

        assertThat(pmo.doubleClicks).isEqualTo(1);
        assertThat(pmo.selection.getTitle()).isEqualTo("B");
    }

    @Test
    void testDoubleClick_Single_PmoMethodIsOptional() {
        var pmo = new SingleSelectionWithoutDoubleClickPmo();
        var grid = createGrid(pmo);

        assertThatCode(() -> GridKt._doubleClickItem(grid, 1)).doesNotThrowAnyException();

        assertThat(pmo.selection.getTitle()).isEqualTo("B");
    }

    @Test
    void testSelection_Multi_SelectionOfUserIsPassedToPmo() {
        var pmo = new MultiSelectionPmo();
        var grid = createGrid(pmo);

        GridKt._selectAll(grid);

        assertThat(pmo.selection).hasSize(2);
    }

    @Test
    void testSelection_Single_InitialSelectionOfPmoIsShownInGrid() {
        var pmo = new SingleSelectionPmo();
        pmo.selection = pmo.rows.get(1);
        var grid = createGrid(pmo);

        assertThat(grid.getSelectedItems()).containsExactly(pmo.rows.get(1));
    }

    @Test
    void testSelection_Multi_InitialSelectionOfPmoIsShownInGrid() {
        var pmo = new MultiSelectionPmo();
        pmo.selection = Set.copyOf(pmo.rows);
        var grid = createGrid(pmo);

        assertThat(grid.getSelectedItems()).containsExactlyInAnyOrderElementsOf(pmo.rows);
    }

    @Test
    void testSelection_Single_ChangedSelectionOfPmoIsShownInGrid() {
        var pmo = new SingleSelectionPmo();
        var grid = createGrid(pmo);

        pmo.selection = pmo.rows.get(0);
        bindingContext.modelChanged();

        assertThat(grid.getSelectedItems()).containsExactly(pmo.rows.get(0));
    }

    @Test
    void testSelection_Multi_ChangedSelectionOfPmoIsShownInGrid() {
        var pmo = new MultiSelectionPmo();
        var grid = createGrid(pmo);

        pmo.selection = Set.of(pmo.rows.get(1));
        bindingContext.modelChanged();

        assertThat(grid.getSelectedItems()).containsExactly(pmo.rows.get(1));
    }

    @Test
    void testSelection_Single_FutureItemsAreRejected() {
        assertThatThrownBy(() -> createGrid(new FutureSingleSelectionPmo()))
                .hasRootCauseInstanceOf(IllegalStateException.class)
                .hasStackTraceContaining("CompletableFuture");
    }

    @Test
    void testSelection_Multi_FutureItemsAreRejected() {
        assertThatThrownBy(() -> createGrid(new FutureMultiSelectionPmo()))
                .hasRootCauseInstanceOf(IllegalStateException.class)
                .hasStackTraceContaining("CompletableFuture");
    }

    @Test
    void testSelection_None_FutureItemsAreAllowed() {
        assertThatCode(() -> createGrid(new FutureNoSelectionPmo())).doesNotThrowAnyException();
    }

    @SuppressWarnings("unchecked")
    private Grid<Row> createGrid(Object pmo) {
        return _get(VaadinUiCreator.createComponent(pmo, bindingContext), Grid.class);
    }

    public static class Row {

        private final String title;

        public Row(String title) {
            this.title = title;
        }

        @UILabel(position = 10)
        public String getTitle() {
            return title;
        }
    }

    @UISection
    public static class NoSelectionPmo {

        @UITableComponent(position = 10, rowPmoClass = Row.class)
        public List<Row> getRows() {
            return List.of(new Row("A"));
        }
    }

    @UISection
    public static class SingleSelectionPmo {

        private final List<Row> rows = List.of(new Row("A"), new Row("B"));

        private Row selection;
        private int doubleClicks;

        @UITableComponent(position = 10, rowPmoClass = Row.class, selectionMode = SelectionMode.SINGLE)
        public List<Row> getRows() {
            return rows;
        }

        public Row getRowsSelection() {
            return selection;
        }

        public void setRowsSelection(Row selection) {
            this.selection = selection;
        }

        public void rowsOnDoubleClick() {
            doubleClicks++;
        }
    }

    @UISection
    public static class SingleSelectionWithoutDoubleClickPmo {

        private final List<Row> rows = List.of(new Row("A"), new Row("B"));

        private Row selection;

        @UITableComponent(position = 10, rowPmoClass = Row.class, selectionMode = SelectionMode.SINGLE)
        public List<Row> getRows() {
            return rows;
        }

        public Row getRowsSelection() {
            return selection;
        }

        public void setRowsSelection(Row selection) {
            this.selection = selection;
        }
    }

    @UISection
    public static class MultiSelectionPmo {

        private final List<Row> rows = List.of(new Row("A"), new Row("B"));

        private Set<Row> selection = Set.of();

        @UITableComponent(position = 10, rowPmoClass = Row.class, selectionMode = SelectionMode.MULTI)
        public List<Row> getRows() {
            return rows;
        }

        public Set<Row> getRowsSelection() {
            return selection;
        }

        public void setRowsSelection(Set<Row> selection) {
            this.selection = selection;
        }
    }

    @UISection
    public static class FutureSingleSelectionPmo {

        @UITableComponent(position = 10, rowPmoClass = Row.class, selectionMode = SelectionMode.SINGLE)
        public CompletableFuture<List<Row>> getRows() {
            return CompletableFuture.completedFuture(List.of(new Row("A")));
        }

        public Row getRowsSelection() {
            return null;
        }

        public void setRowsSelection(Row selection) {
            // not needed
        }

        public void rowsOnDoubleClick() {
            // not needed
        }
    }

    @UISection
    public static class FutureMultiSelectionPmo {

        @UITableComponent(position = 10, rowPmoClass = Row.class, selectionMode = SelectionMode.MULTI)
        public CompletableFuture<List<Row>> getRows() {
            return CompletableFuture.completedFuture(List.of(new Row("A")));
        }

        public Set<Row> getRowsSelection() {
            return Set.of();
        }

        public void setRowsSelection(Set<Row> selection) {
            // not needed
        }
    }

    @UISection
    public static class FutureNoSelectionPmo {

        @UITableComponent(position = 10, rowPmoClass = Row.class)
        public CompletableFuture<List<Row>> getRows() {
            return CompletableFuture.completedFuture(List.of(new Row("A")));
        }
    }
}
