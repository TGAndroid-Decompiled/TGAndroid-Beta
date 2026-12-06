package defpackage;

import org.telegram.ui.LaunchActivity;
public final class z46 implements p98 {
    public final byte a;
    public final vba b;

    public z46(vba vbaVar, byte b) {
        this.a = b;
        this.b = vbaVar;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        vba vbaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    vbaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    vbaVar.run();
                    return;
                }
                return;
        }
    }
}
