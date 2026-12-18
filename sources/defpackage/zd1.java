package defpackage;
public final class zd1 implements Runnable {
    public final byte a;
    public final htb b;

    public zd1(htb htbVar, byte b) {
        this.a = b;
        this.b = htbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        htb htbVar = this.b;
        switch (b) {
            case 0:
                htbVar.n();
                return;
            case 1:
                htbVar.N0 = false;
                htbVar.O0 = Integer.MIN_VALUE;
                htbVar.invalidate();
                htbVar.V0.setVisibility(0);
                htbVar.W0.setVisibility(0);
                return;
            default:
                qtb qtbVar = htbVar.V1;
                gtb gtbVar = qtbVar.b1;
                if (gtbVar != null) {
                    gtbVar.S = false;
                    gtbVar.b();
                    gtb gtbVar2 = qtbVar.b1;
                    gtbVar2.m(0L);
                    fbc fbcVar = gtbVar2.J;
                    if (fbcVar != null) {
                        fbcVar.setProgress(0L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
