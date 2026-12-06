package defpackage;

import org.telegram.ui.LaunchActivity;
public final class y46 implements mkc {
    public final byte a;
    public final vba b;

    public y46(vba vbaVar, byte b) {
        this.a = b;
        this.b = vbaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vba vbaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (vbaVar != null && "paid".equals(str)) {
                    vbaVar.run();
                    return;
                }
                return;
            default:
                if (vbaVar != null && "paid".equals(str)) {
                    vbaVar.run();
                    return;
                }
                return;
        }
    }
}
