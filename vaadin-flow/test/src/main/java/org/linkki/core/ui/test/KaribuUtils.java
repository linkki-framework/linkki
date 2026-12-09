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

import java.util.List;
import java.util.logging.Logger;

import org.linkki.core.binding.validation.message.Severity;

import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;

/**
 * @deprecated use {@link UiTestUtils} instead.
 */
@Deprecated(since = "2.11.0")
public class KaribuUtils {

    public static final Logger LOGGER = UiTestUtils.LOGGER;

    private KaribuUtils() {
        // Utility Class
    }

    /**
     * Returns the root component. If it is not of the given type, a test failure is caused.
     *
     * @deprecated Use {@link UiTestUtils#getRootComponent(Class)} instead.
     */
    @Deprecated(since = "2.11.0")
    public static <T extends Component> T getRootComponent(Class<T> type) {
        return UiTestUtils.getRootComponent(type);
    }

    /**
     * Gets a component of the given class with the given ID.
     *
     * @see com.github.mvysny.kaributesting.v10.LocatorJ#_get(Class, java.util.function.Consumer)
     * @deprecated Use {@link UiTestUtils#getWithId(Class, String)} instead.
     */
    @Deprecated(since = "2.11.0")
    public static <T extends Component> T getWithId(Class<T> componentClass, String id) {
        return UiTestUtils.getWithId(componentClass, id);
    }

    /**
     * Gets a component of the given class with the given ID in the given parent component.
     *
     * @see com.github.mvysny.kaributesting.v10.LocatorJ#_get(Class, java.util.function.Consumer)
     * @deprecated Use {@link UiTestUtils#getWithId(Component, Class, String)} instead.
     */
    @Deprecated(since = "2.11.0")
    public static <T extends Component> T getWithId(Component parent, Class<T> componentClass, String id) {
        return UiTestUtils.getWithId(parent, componentClass, id);
    }

    /**
     * Prints out all {@link Component component}-classnames in
     * {@link com.vaadin.flow.component.UI#getCurrent()} in hierarchical order
     *
     * @deprecated Use {@link UiTestUtils#printComponentTree()} instead.
     */
    @Deprecated(since = "2.11.0")
    public static String printComponentTree() {
        return UiTestUtils.printComponentTree();
    }

    /**
     * Prints out the given component.
     *
     * @deprecated Use {@link UiTestUtils#printComponentTree(Component)} instead.
     */
    @Deprecated(since = "2.11.0")
    public static String printComponentTree(Component component) {
        return UiTestUtils.printComponentTree(component);
    }

    /**
     * Gets the DOM of the given {@link Component component} in a hierarchical order
     *
     * @deprecated Use {@link UiTestUtils#getComponentTree(Component)} instead.
     */
    @Deprecated(since = "2.11.0")
    public static String getComponentTree(Component component) {
        return UiTestUtils.getComponentTree(component);
    }

    /**
     * Gets the text content of the given component.
     *
     * @deprecated Use {@link UiTestUtils#getTextContent(Component)} instead.
     */
    @Deprecated(since = "2.11.0")
    public static String getTextContent(Component component) {
        return UiTestUtils.getTextContent(component);
    }

    /**
     * Utilities for the {@link com.vaadin.flow.component.UI} class.
     */
    public static class UI {

        private UI() {
            // utility class
        }

        /**
         * Pushes the current UI
         *
         * @see #push()
         * @deprecated Use {@link UiTestUtils.UI#push()} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void push() {
            UiTestUtils.UI.push();
        }

        /**
         * Manually executes the UI access as atmosphere is not present with the Karibu setup.
         * <p>
         * Waits until the UI.access call has reached the session, then manually executes the
         * command.
         *
         * @deprecated Use {@link UiTestUtils.UI#push(com.vaadin.flow.component.UI)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void push(com.vaadin.flow.component.UI ui) {
            UiTestUtils.UI.push(ui);
        }

        /**
         * Simulates a browser refresh.
         *
         * @since 2.9.0
         * @deprecated Use {@link UiTestUtils.UI#refresh()} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void refresh() {
            UiTestUtils.UI.refresh();
        }
    }

    /**
     * Utilities for the {@link AbstractField} und its subclasses (i.e.
     * {@link com.vaadin.flow.component.textfield.TextField},
     * {@link com.vaadin.flow.component.checkbox.Checkbox}, ...).
     */
    public static class Fields {

        private Fields() {
            // utility class
        }

        /**
         * @deprecated Use {@link UiTestUtils.Fields#setValue(AbstractField, Object)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <C extends AbstractField<C, T>, T> void setValue(C field, T value) {
            UiTestUtils.Fields.setValue(field, value);
        }

        /**
         * To set the value of a field in a parent layout, use
         * {@link #getWithId(Component, Class, String)} with
         * {@link #setValue(AbstractField, Object)} instead.
         *
         * @deprecated Use {@link UiTestUtils.Fields#setValue(Class, String, Object)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <C extends AbstractField<C, T>, T> void setValue(Class<C> clazz,
                String id,
                T value) {
            UiTestUtils.Fields.setValue(clazz, id, value);
        }

    }

    /**
     * Utilities for {@link ComboBox}.
     */
    public static class ComboBoxes extends Fields {

        private ComboBoxes() {
            // utility class
        }

        /**
         * Gets a combo box with the given ID in the given parent without producing unchecked
         * warning.
         *
         * @deprecated Use {@link UiTestUtils.ComboBoxes#getWithId(Component, String)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T> ComboBox<T> getWithId(Component parent, String id) {
            return UiTestUtils.ComboBoxes.getWithId(parent, id);
        }

        /**
         * Gets a combo box with the given ID without producing unchecked warning.
         *
         * @deprecated Use {@link UiTestUtils.ComboBoxes#getWithId(String)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T> ComboBox<T> getWithId(String id) {
            return UiTestUtils.ComboBoxes.getWithId(id);
        }

        /**
         * Sets the value in a combo box without producing unchecked warning
         *
         * @deprecated Use {@link UiTestUtils.ComboBoxes#setValue(String, Object)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T> void setValue(String id, T value) {
            UiTestUtils.ComboBoxes.setValue(id, value);
        }

        /**
         * Sets the value in a combo box to the value that corresponds to the given label
         *
         * @deprecated Use {@link UiTestUtils.ComboBoxes#setValueByLabel(String, String)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void setValueByLabel(String id, String label) {
            UiTestUtils.ComboBoxes.setValueByLabel(id, label);
        }

        /**
         * Sets the value in a combo box to the value that corresponds to the given label
         *
         * @deprecated Use {@link UiTestUtils.ComboBoxes#setValueByLabel(Component, String, String)}
         *             instead.
         */
        @Deprecated(since = "2.11.0")
        public static void setValueByLabel(Component parent, String id, String label) {
            UiTestUtils.ComboBoxes.setValueByLabel(parent, id, label);
        }

        /**
         * Sets the value in a combo box to the value that corresponds to the given label
         *
         * @deprecated Use {@link UiTestUtils.ComboBoxes#setValueByLabel(ComboBox, String)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void setValueByLabel(ComboBox<?> comboBox, String label) {
            UiTestUtils.ComboBoxes.setValueByLabel(comboBox, label);
        }
    }

    /**
     * Utilities for notifications created with NotificationUtil.
     */
    public static class Notifications {

        private Notifications() {
            // utility class
        }

        /**
         * Returns the currently opened notification. If zero or multiple notifications are present,
         * a test failure is caused.
         *
         * @deprecated Use {@link UiTestUtils.Notifications#get()} instead.
         */
        @Deprecated(since = "2.11.0")
        public static Notification get() {
            return UiTestUtils.Notifications.get();
        }

        /**
         * Returns the title of a notification that is created with NotificationUtil.
         *
         * @deprecated Use {@link UiTestUtils.Notifications#getTitle(Notification)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static String getTitle(Notification notification) {
            return UiTestUtils.Notifications.getTitle(notification);
        }

        /**
         * Returns the description of the notification that is created with NotificationUtil.
         * <p>
         * If the notification is not created with a description, use
         * {@link #getContentComponents(Notification)} instead.
         *
         * @deprecated Use {@link UiTestUtils.Notifications#getDescription(Notification)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static String getDescription(Notification notification) {
            return UiTestUtils.Notifications.getDescription(notification);
        }

        /**
         * Returns the content components of a notification that is created with NotificationUtil.
         *
         * @deprecated Use {@link UiTestUtils.Notifications#getContentComponents(Notification)}
         *             instead.
         */
        @Deprecated(since = "2.11.0")
        public static List<Component> getContentComponents(Notification notification) {
            return UiTestUtils.Notifications.getContentComponents(notification);
        }

        /**
         * @deprecated Use {@link UiTestUtils.Notifications#getSeverity(Notification)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static Severity getSeverity(Notification notification) {
            return UiTestUtils.Notifications.getSeverity(notification);
        }
    }

    /**
     * Provides methods to interact with OkCancelDialog.
     * <p>
     * To retrieve the currently opened OkCancelDialog, use
     * {@link com.github.mvysny.kaributesting.v10.LocatorJ#_get(Class)}.
     */
    public static class Dialogs {

        private Dialogs() {
            // utility class
        }

        /**
         * Returns the OK button of the OkCancelDialog.
         * <p>
         * Note that the handler will only be triggered if the dialog is opened.
         *
         * @deprecated Use {@link UiTestUtils.Dialogs#getOkButton(Composite)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static Button getOkButton(Composite<Dialog> dialog) {
            return UiTestUtils.Dialogs.getOkButton(dialog);
        }

        /**
         * Clicks on the OK button in the dialog, assuming that there is only one visible dialog.
         *
         * @deprecated Use {@link UiTestUtils.Dialogs#clickOkButton()} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void clickOkButton() {
            UiTestUtils.Dialogs.clickOkButton();
        }

        /**
         * Returns the cancel button of the OkCancelDialog.
         * <p>
         * Note that the handler will only be triggered if the dialog is opened.
         *
         * @deprecated Use {@link UiTestUtils.Dialogs#getCancelButton(Composite)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static Button getCancelButton(Composite<Dialog> dialog) {
            return UiTestUtils.Dialogs.getCancelButton(dialog);
        }

        /**
         * Clicks on the cancel button in the dialog, assuming that there is only one visible
         * dialog.
         *
         * @deprecated Use {@link UiTestUtils.Dialogs#clickCancelButton()} instead.
         */
        @Deprecated(since = "2.11.0")
        public static void clickCancelButton() {
            UiTestUtils.Dialogs.clickCancelButton();
        }

        /**
         * Returns the content components in a dialog.
         *
         * @deprecated Use {@link UiTestUtils.Dialogs#getContents(Composite)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static List<Component> getContents(Composite<Dialog> dialog) {
            return UiTestUtils.Dialogs.getContents(dialog);
        }

        /**
         * Returns the component of the first shown validation message in the OkCancelDialog.
         *
         * @deprecated Use {@link UiTestUtils.Dialogs#getFirstMessage(Composite)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static Component getFirstMessage(Composite<Dialog> dialog) {
            return UiTestUtils.Dialogs.getFirstMessage(dialog);
        }
    }

    /**
     * Utilities for {@link Grid}.
     */
    public static class Grids {

        private Grids() {
            // utility class
        }

        /**
         * Gets the grid without producing unchecked warning.
         *
         * @deprecated Use {@link UiTestUtils.Grids#get(Component)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T> Grid<T> get(Component parent) {
            return UiTestUtils.Grids.get(parent);
        }

        /**
         * Gets the grid that is created from the given PMO class without producing unchecked
         * warning.
         *
         * @deprecated Use {@link UiTestUtils.Grids#getWithPmo(Class)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T> Grid<T> getWithPmo(Class<?> pmoClass) {
            return UiTestUtils.Grids.getWithPmo(pmoClass);
        }

        /**
         * Returns a list of the texts displayed in each row of a {@link com.vaadin.flow.component.grid.Grid.Column}.
         *
         * @deprecated Use {@link UiTestUtils.Grids#getTextContentsInColumn(Grid, String)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T> List<String> getTextContentsInColumn(Grid<T> grid, String columnKey) {
            return UiTestUtils.Grids.getTextContentsInColumn(grid, columnKey);
        }
    }

    /**
     * Utilities for layouts.
     */
    public static class Layouts {

        private Layouts() {
            // utility class
        }

        /**
         * Gets the layout that is based on a specific pmo class.
         *
         * @deprecated Use {@link UiTestUtils.Layouts#getWithPmo(Class, Class)} instead.
         */
        @Deprecated(since = "2.11.0")
        public static <T extends Component> T getWithPmo(Class<T> componentClass, Class<?> pmoClass) {
            return UiTestUtils.Layouts.getWithPmo(componentClass, pmoClass);
        }

    }
}
