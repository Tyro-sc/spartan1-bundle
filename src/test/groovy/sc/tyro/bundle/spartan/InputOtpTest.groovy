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

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import sc.tyro.bundle.html5.P
import sc.tyro.bundle.spartan.component.form.InputOtp

import static sc.tyro.bundle.spartan.SpartanDsl.*
import static sc.tyro.bundle.spartan.SpartanTestExtension.BASE_URL
import static sc.tyro.core.Tyro.*

@ExtendWith(SpartanTestExtension)
class InputOtpTest {
    @BeforeEach
    void open() {
        visit "${BASE_URL}input-otp"
    }

    @Test
    void 'enter, assert, clear, and verify disabled OTP input'() {
        InputOtp otp = inputOtp('#otp-code')
        otp.should {
            be visible
            be enabled
            be empty
            have length(6)
        }

        otp.value('123456')
        otp.should {
            be filled
            have value('123456')
        }
        ($('#otp-value') as P).should { have text('Code: 123456') }

        clear otp
        otp.should { be empty }

        InputOtp disabledOtp = inputOtp('#otp-disabled')
        disabledOtp.should {
            be disabled
            have length(4)
            have value('1234')
        }
        disabledOtp.value('9999')
        disabledOtp.should { have value('1234') }
    }
}
