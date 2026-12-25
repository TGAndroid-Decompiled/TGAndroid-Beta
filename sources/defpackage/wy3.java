package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class wy3 extends ci0 {
    public final q4b s;
    public TLObject w;

    public wy3(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i;
        float f;
        float f2;
        this.c.setVisibility(8);
        q4b q4bVar = this.e;
        int i2 = d7c.v6;
        f8c.W(q4bVar, i2, z6cVar);
        q4b q4bVar2 = new q4b(context);
        this.s = q4bVar2;
        q4bVar2.setTextSize(16);
        f8c.W(q4bVar2, i2, z6cVar);
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        q4bVar2.setGravity(i);
        addView(q4bVar2);
        boolean z = uo6.a0;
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
        q4bVar2.setLayoutParams(eff.d(-1, -2.0f, i3, f, 0.0f, f2, 0.0f));
    }

    @Override
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}
