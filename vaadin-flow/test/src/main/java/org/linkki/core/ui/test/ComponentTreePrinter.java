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

package org.linkki.core.ui.test;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import com.vaadin.browserless.component.GridUtils;
import com.vaadin.browserless.internal.PrettyPrintTree;
import com.vaadin.browserless.internal.TestingLifecycleHooks;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridTester;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.component.treegrid.TreeGridTester;
import com.vaadin.flow.data.renderer.ComponentRenderer;

/**
 * Prints a {@link Component} and all its children as a tree, based on the {@link PrettyPrintTree} of
 * Vaadin Browserless.
 * <p>
 * Vaadin does not print the rows of a {@link Grid} and omits the properties of its columns. Both
 * are added here.
 */
final class ComponentTreePrinter {

    private ComponentTreePrinter() {
        // utility class
    }

    static String print(Component component) {
        return getPrettyPrintTree(component).print();
    }

    private static PrettyPrintTree getPrettyPrintTree(Component component) {
        var result = new PrettyPrintTree(toPrettyString(component), new ArrayList<>());
        for (var child : getAllChildren(component)) {
            result.getChildren().add(getPrettyPrintTree(child));
        }
        return result;
    }

    private static String toPrettyString(Component component) {
        return component instanceof Grid.Column<?> column ? describeColumn(column)
                : PrettyPrintTree.toPrettyString(component);
    }

    private static String describeColumn(Grid.Column<?> column) {
        var properties = new ArrayList<String>();
        if (column.getHeaderText() != null && !column.getHeaderText().isBlank()) {
            properties.add("header='" + column.getHeaderText() + "'");
        }
        if (column.getKey() != null && !column.getKey().isBlank()) {
            properties.add("key='" + column.getKey() + "'");
        }
        if (column.isResizable()) {
            properties.add("resizable");
        }
        if (column.isAutoWidth()) {
            properties.add("autoWidth");
        }
        if (column.isSortable()) {
            properties.add("sortable");
        }
        properties.add("flexGrow=" + column.getFlexGrow());
        return "Column[" + String.join(", ", properties) + "]";
    }

    private static List<Component> getAllChildren(Component component) {
        var children = new ArrayList<>(TestingLifecycleHooks.getTestingLifecycleHook().getAllChildren(component));
        if (component instanceof Grid<?> grid) {
            children.addAll(Row.fromGrid(grid));
        }
        return children;
    }

    @Tag("irrelevant")
    private static class Row extends Component {

        @Serial
        private static final long serialVersionUID = 1L;
        private final String prettyPrintRow;

        private Row(String prettyPrintRow) {
            this.prettyPrintRow = prettyPrintRow;
        }

        @Override
        public String toString() {
            return prettyPrintRow;
        }

        private static List<Row> fromGrid(Grid<?> grid) {
            return IntStream.range(0, GridUtils._size(grid))
                    .mapToObj(i -> getFormattedRow(grid, i))
                    .map(Row::new)
                    .toList();
        }

        private static <T> String getFormattedRow(Grid<T> grid, int rowIndex) {
            var formattedRow = getCells(grid, rowIndex).toString();

            if (grid instanceof TreeGrid<T> treeGrid) {
                var item = GridUtils._get(treeGrid, rowIndex);
                if (treeGrid.isExpanded(item)) {
                    formattedRow += ", expanded";
                } else if (treeGrid.getDataCommunicator().hasChildren(item)) {
                    formattedRow += ", collapsed";
                } else {
                    formattedRow += ", isLeaf";
                }
            }
            return formattedRow;
        }

        @SuppressWarnings("unchecked")
        private static <T> List<String> getCells(Grid<T> grid, int rowIndex) {
            var tester = grid instanceof TreeGrid<T> treeGrid
                    ? new DetachedTreeGridTester<T>(treeGrid)
                    : new DetachedGridTester<T>(grid);
            var item = GridUtils._get(grid, rowIndex);
            var visibleColumns = grid.getColumns().stream().filter(Grid.Column::isVisible).toList();
            return IntStream.range(0, visibleColumns.size())
                    .mapToObj(column -> visibleColumns.get(column)
                            .getRenderer() instanceof ComponentRenderer<?, ?> renderer
                                    ? PrettyPrintTree
                                            .toPrettyString(((ComponentRenderer<?, T>)renderer).createComponent(item))
                                    : tester.getCellText(rowIndex, column))
                    .toList();
        }

        /**
         * The testers refuse to read grids that are detached or hidden, but a component tree must
         * be printable anyway.
         */
        private static final class DetachedGridTester<T> extends GridTester<Grid<T>, T> {
            private DetachedGridTester(Grid<T> grid) {
                super(grid);
            }

            @Override
            protected void ensureVisible() {
                // printing must also work for grids that are not attached or not visible
            }
        }

        private static final class DetachedTreeGridTester<T> extends TreeGridTester<TreeGrid<T>, T> {
            private DetachedTreeGridTester(TreeGrid<T> grid) {
                super(grid);
            }

            @Override
            protected void ensureVisible() {
                // printing must also work for grids that are not attached or not visible
            }
        }
    }
}
