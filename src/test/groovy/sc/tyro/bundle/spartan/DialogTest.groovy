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
import sc.tyro.bundle.html5.P
import sc.tyro.bundle.spartan.component.overlay.AlertDialog
import sc.tyro.bundle.spartan.component.overlay.Dialog

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class DialogTest {
    @Test
    void 'open dialog, verify title and description, and close it'() {
        visit "${BASE_URL}dialog"

        clickOn button('Edit Profile')
        Dialog d = dialog()
        d.should {
            be visible
            have title('Edit Profile')
            have text('Make changes to your profile here.')
        }

        close d
        d.should { be hidden }
    }

    @Test
    void 'close dialog without close button falls back to escape key'() {
        visit "${BASE_URL}dialog"

        clickOn button('Open Frameless Dialog')
        Dialog d = dialog()
        d.should {
            be visible
            have title('Keyboard Dismiss')
            have text('Press Escape to close this dialog.')
        }

        close d
        d.should { be hidden }
    }

    @Test
    void 'open alert dialog, verify title and description, and confirm'() {
        visit "${BASE_URL}alert-dialog"

        clickOn button('Delete Account')
        AlertDialog alert = alertDialog()
        alert.should {
            be visible
            have title('Are you absolutely sure?')
            have text('This action cannot be undone.')
        }

        alert.confirm()
        alert.should { be hidden }
        ($('#alert-status') as P).should { have text('Status: deleted') }
    }
}
