package defpackage;

import org.telegram.tgnet.TLObject;
public final class yl3 extends jz9 {
    public final z0a t;

    public yl3(z0a z0aVar) {
        super(false);
        this.t = z0aVar;
    }

    @Override
    public final boolean d(TLObject tLObject) {
        return this.t.F(tLObject);
    }
}
