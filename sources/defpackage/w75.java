package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class w75 extends PasscodeActivity {
    public final boolean[] X;
    public final glc Y;

    public w75(boolean[] zArr, glc glcVar) {
        super(3);
        this.X = zArr;
        this.Y = glcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
