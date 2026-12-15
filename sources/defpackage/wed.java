package defpackage;
public final class wed extends igd {
    public final byte h;
    public final Object n;

    public wed(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                xed xedVar = (xed) ((wha) this.n).b;
                xedVar.b.b("unlinkToDeath", new Object[0]);
                xedVar.n.asBinder().unlinkToDeath(xedVar.k, 0);
                xedVar.n = null;
                xedVar.g = false;
                return;
            default:
                synchronized (((xed) this.n).f) {
                    if (((xed) this.n).l.get() > 0 && ((xed) this.n).l.decrementAndGet() > 0) {
                        ((xed) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    xed xedVar2 = (xed) this.n;
                    if (xedVar2.n != null) {
                        xedVar2.b.b("Unbind from service.", new Object[0]);
                        xed xedVar3 = (xed) this.n;
                        xedVar3.a.unbindService(xedVar3.m);
                        xedVar2 = (xed) this.n;
                        xedVar2.g = false;
                        xedVar2.n = null;
                        xedVar2.m = null;
                    }
                    xedVar2.e();
                    return;
                }
        }
    }
}
