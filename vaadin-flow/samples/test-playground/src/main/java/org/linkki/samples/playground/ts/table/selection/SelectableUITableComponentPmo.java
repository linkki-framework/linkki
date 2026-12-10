/*
 * Copyright Faktor Zehn GmbH.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */

package org.linkki.samples.playground.ts.table.selection;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.linkki.core.ui.aspects.annotation.BindHeight;
import org.linkki.core.ui.element.annotation.UILabel;
import org.linkki.core.ui.element.annotation.UITableComponent;
import org.linkki.core.ui.layout.annotation.SectionLayout;
import org.linkki.core.ui.layout.annotation.UISection;
import org.linkki.core.ui.nested.annotation.UINestedComponent;

import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.notification.Notification;

import edu.umd.cs.findbugs.annotations.CheckForNull;

/**
 * Tables created with {@link UITableComponent} that have a selection. The selection of the PMO is
 * shown in the table, and the selection of the user is passed to the PMO.
 */
@UISection(layout = SectionLayout.VERTICAL)
public class SelectableUITableComponentPmo {

    private final SingleSelectionSectionPmo singleSelectionTable = new SingleSelectionSectionPmo();
    private final MultiSelectionSectionPmo multiSelectionTable = new MultiSelectionSectionPmo();

    @UINestedComponent(position = 10)
    public SingleSelectionSectionPmo getSingleSelectionTable() {
        return singleSelectionTable;
    }

    @UINestedComponent(position = 20)
    public MultiSelectionSectionPmo getMultiSelectionTable() {
        return multiSelectionTable;
    }

    private static List<SelectableRowPmo> createRows() {
        return IntStream.rangeClosed(1, 5).mapToObj(i -> new SelectableRowPmo("Person " + i, 20 + i)).toList();
    }

    @UISection(caption = "Single selection", layout = SectionLayout.VERTICAL)
    public static class SingleSelectionSectionPmo {

        private final List<SelectableRowPmo> rows = createRows();

        @CheckForNull
        private SelectableRowPmo selection;

        public SingleSelectionSectionPmo() {
            selection = null;
        }

        @BindHeight("150px")
        @UITableComponent(position = 10, rowPmoClass = SelectableRowPmo.class, selectionMode = SelectionMode.SINGLE)
        public List<SelectableRowPmo> getRows() {
            return rows;
        }

        @CheckForNull
        public SelectableRowPmo getRowsSelection() {
            return selection;
        }

        public void setRowsSelection(@CheckForNull SelectableRowPmo selection) {
            this.selection = selection;
        }

        public void rowsOnDoubleClick() {
            var doubleClicked = selection;
            if (doubleClicked != null) {
                Notification.show("Double click on " + doubleClicked.name());
            }
        }

        @UILabel(position = 20, label = "Selected row:")
        public String getSelectedRow() {
            var selectedRow = selection;
            return selectedRow == null ? "none" : selectedRow.name();
        }
    }

    @UISection(caption = "Multi selection", layout = SectionLayout.VERTICAL)
    public static class MultiSelectionSectionPmo {

        private final List<SelectableRowPmo> rows = createRows();

        private Set<SelectableRowPmo> selection = Set.of();

        @BindHeight("150px")
        @UITableComponent(position = 10, rowPmoClass = SelectableRowPmo.class, selectionMode = SelectionMode.MULTI)
        public List<SelectableRowPmo> getRows() {
            return rows;
        }

        public Set<SelectableRowPmo> getRowsSelection() {
            return selection;
        }

        public void setRowsSelection(Set<SelectableRowPmo> selection) {
            this.selection = selection;
        }

        @UILabel(position = 20, label = "Selected rows:")
        public String getSelectedRows() {
            return selection.isEmpty() ? "none"
                    : selection.stream().map(SelectableRowPmo::name).sorted().collect(Collectors.joining(", "));
        }
    }

    public record SelectableRowPmo(@UILabel(position = 10, label = "Name") String name,
            @UILabel(position = 20, label = "Age") int age) {
    }
}
