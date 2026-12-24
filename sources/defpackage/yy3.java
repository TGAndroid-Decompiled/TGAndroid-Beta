package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class yy3 extends ci0 {
    public final p5b s;
    public TLObject w;

    public yy3(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        p5b p5bVar = this.e;
        int i2 = l8c.v6;
        n9c.W(p5bVar, i2, h8cVar);
        p5b p5bVar2 = new p5b(context);
        this.s = p5bVar2;
        p5bVar2.setTextSize(16);
        n9c.W(p5bVar2, i2, h8cVar);
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        p5bVar2.setGravity(i);
        addView(p5bVar2);
        boolean z = xo6.a0;
        int i3 = (z ? 3 : 5) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 20.0f;
        }
        p5bVar2.setLayoutParams(mgf.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
