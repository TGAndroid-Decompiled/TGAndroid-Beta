package defpackage;

import org.telegram.ui.ActionBar.e;
public final class y2c implements Runnable {
    public final byte a;
    public final d3c b;

    public y2c(d3c d3cVar, byte b) {
        this.a = b;
        this.b = d3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d3c d3cVar = this.b;
        switch (b) {
            case 0:
                new op8((e) d3cVar, 11, false).show();
                return;
            default:
                d3cVar.e.requestFocus();
                gl.F3(d3cVar.e);
                return;
        }
    }
}
