package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class y85 extends PasscodeActivity {
    public final boolean[] X;
    public final cqc Y;

    public y85(boolean[] zArr, cqc cqcVar) {
        super(3);
        this.X = zArr;
        this.Y = cqcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
