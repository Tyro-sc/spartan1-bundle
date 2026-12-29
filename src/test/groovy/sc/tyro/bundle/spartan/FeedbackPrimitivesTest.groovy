/*
 * Copyright © ${year} Ovea (d.avenante@gmail.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package sc.tyro.bundle.spartan

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import sc.tyro.bundle.spartan.component.feedback.Alert
import sc.tyro.bundle.spartan.component.feedback.Badge
import sc.tyro.bundle.spartan.component.feedback.Empty
import sc.tyro.bundle.spartan.component.feedback.Spinner
import sc.tyro.core.component.ProgressBar

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class FeedbackPrimitivesTest {
    @Test
    void 'read and update Spartan Progress via tyro-core ProgressBar'() {
        visit "${SpartanTestExtension.BASE_URL}progress"

        ProgressBar pb = progressBar('Upload progress')
        pb.should {
            be visible
            have value(40)
            have maximum(100)
        }

        clickOn button('Advance')
        pb.should { have value(85) }
    }

    @Test
    void 'read Spartan Alert title and description'() {
        visit "${SpartanTestExtension.BASE_URL}alert"

        Alert info = alert('#info-alert')
        info.should {
            be visible
            have title('Heads up!')
            have text('You can add components to your app using the CLI.')
        }

        Alert err = alert('#error-alert')
        err.should {
            be visible
            have title('Error')
            have text('Your session has expired. Please log in again.')
        }
    }

    @Test
    void 'read Spartan Badge text'() {
        visit "${SpartanTestExtension.BASE_URL}badge"

        Badge status = badge('#status-badge')
        status.should {
            be visible
            have text('Active')
        }
        badge('#beta-badge').should { have text('Beta') }
    }

    @Test
    void 'assert Spartan Spinner visibility toggle'() {
        visit "${SpartanTestExtension.BASE_URL}spinner"

        Spinner s = spinner('#loading-spinner')
        s.should { be visible }

        clickOn button('Toggle Loading')
        s.should { be hidden }
    }

    @Test
    void 'read Spartan Empty state title and description'() {
        visit "${SpartanTestExtension.BASE_URL}empty"

        Empty e = emptyState('#empty-projects')
        e.should {
            be visible
            have title('No projects yet')
            have text('Create your first project to get started.')
        }
    }
}
