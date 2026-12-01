package defpackage;

import org.telegram.ui.ActionBar.e;
public final class w2c implements Runnable {
    public final byte a;
    public final b3c b;

    public w2c(b3c b3cVar, byte b) {
        this.a = b;
        this.b = b3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b3c b3cVar = this.b;
        switch (b) {
            case 0:
                new np8((e) b3cVar, 11, false).show();
                return;
            default:
                b3cVar.e.requestFocus();
                gl.F3(b3cVar.e);
                return;
        }
    }
}
