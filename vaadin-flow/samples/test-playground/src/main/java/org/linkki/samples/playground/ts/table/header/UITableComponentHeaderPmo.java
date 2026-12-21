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

package org.linkki.samples.playground.ts.table.header;

import java.util.List;

import org.linkki.core.ui.aspects.annotation.BindHeight;
import org.linkki.core.ui.element.annotation.UILabel;
import org.linkki.core.ui.element.annotation.UITableComponent;
import org.linkki.core.ui.layout.annotation.SectionLayout;
import org.linkki.core.ui.layout.annotation.UISection;
import org.linkki.core.ui.nested.annotation.UINestedComponent;

/**
 * Tables created with {@link UITableComponent} whose column headers are defined differently: using
 * a properties file, an annotation, an empty value or not at all.
 */
@UISection(layout = SectionLayout.VERTICAL)
public class UITableComponentHeaderPmo {

    @UINestedComponent(position = 10)
    public PropertyHeaderSectionPmo getPropertyHeaderTable() {
        return new PropertyHeaderSectionPmo();
    }

    @UINestedComponent(position = 20)
    public AnnotationHeaderSectionPmo getAnnotationHeaderTable() {
        return new AnnotationHeaderSectionPmo();
    }

    @UINestedComponent(position = 30)
    public MixedHeaderSectionPmo getMixedHeaderTable() {
        return new MixedHeaderSectionPmo();
    }

    @UINestedComponent(position = 40)
    public NoHeaderSectionPmo getNoHeaderTable() {
        return new NoHeaderSectionPmo();
    }

    @UINestedComponent(position = 50)
    public EmptyHeaderPropertySectionPmo getEmptyHeaderPropertyTable() {
        return new EmptyHeaderPropertySectionPmo();
    }

    @UISection(caption = "Header defined in properties file", layout = SectionLayout.VERTICAL)
    public static class PropertyHeaderSectionPmo {

        @BindHeight("auto")
        @UITableComponent(position = 10, rowPmoClass = PropertyHeaderRowPmo.class)
        public List<PropertyHeaderRowPmo> getRows() {
            return List.of(new PropertyHeaderRowPmo());
        }
    }

    @UISection(caption = "Header defined in annotation", layout = SectionLayout.VERTICAL)
    public static class AnnotationHeaderSectionPmo {

        @BindHeight("auto")
        @UITableComponent(position = 10, rowPmoClass = AnnotationHeaderRowPmo.class)
        public List<AnnotationHeaderRowPmo> getRows() {
            return List.of(new AnnotationHeaderRowPmo());
        }
    }

    @UISection(caption = "Only some columns have a header", layout = SectionLayout.VERTICAL)
    public static class MixedHeaderSectionPmo {

        @BindHeight("auto")
        @UITableComponent(position = 10, rowPmoClass = MixedHeaderRowPmo.class)
        public List<MixedHeaderRowPmo> getRows() {
            return List.of(new MixedHeaderRowPmo());
        }
    }

    @UISection(caption = "No header defined", layout = SectionLayout.VERTICAL)
    public static class NoHeaderSectionPmo {

        @BindHeight("auto")
        @UITableComponent(position = 10, rowPmoClass = NoHeaderRowPmo.class)
        public List<NoHeaderRowPmo> getRows() {
            return List.of(new NoHeaderRowPmo());
        }
    }

    @UISection(caption = "Header defined as empty value in properties file", layout = SectionLayout.VERTICAL)
    public static class EmptyHeaderPropertySectionPmo {

        @BindHeight("auto")
        @UITableComponent(position = 10, rowPmoClass = EmptyHeaderPropertyRowPmo.class)
        public List<EmptyHeaderPropertyRowPmo> getRows() {
            return List.of(new EmptyHeaderPropertyRowPmo());
        }
    }

    public static class PropertyHeaderRowPmo {

        @UILabel(position = 10)
        public String getFirstName() {
            return "Jane";
        }

        @UILabel(position = 20)
        public String getLastName() {
            return "Doe";
        }
    }

    public static class AnnotationHeaderRowPmo {

        @UILabel(position = 10, label = "First name (annotation)")
        public String getFirstName() {
            return "Jane";
        }

        @UILabel(position = 20, label = "Last name (annotation)")
        public String getLastName() {
            return "Doe";
        }
    }

    public static class MixedHeaderRowPmo {

        @UILabel(position = 10)
        public String getFirstName() {
            return "Jane (header from properties file)";
        }

        @UILabel(position = 20)
        public String getLastName() {
            return "Doe (no header)";
        }

        @UILabel(position = 30, label = "Annotation header")
        public String getCity() {
            return "Dresden (header from annotation)";
        }
    }

    public static class NoHeaderRowPmo {

        @UILabel(position = 10)
        public String getFirstName() {
            return "Jane";
        }

        @UILabel(position = 20)
        public String getLastName() {
            return "Doe";
        }
    }

    public static class EmptyHeaderPropertyRowPmo {

        @UILabel(position = 10)
        public String getFirstName() {
            return "Jane";
        }

        @UILabel(position = 20)
        public String getLastName() {
            return "Doe";
        }
    }
}
