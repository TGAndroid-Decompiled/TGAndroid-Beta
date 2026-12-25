package defpackage;

import android.graphics.RectF;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
public final class xf2 {
    public final boolean a;
    public final ImageReceiver b;
    public final le0 c;
    public final RectF d;
    public final t71 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public StaticLayout i;
    public boolean j;
    public int k;
    public int[] l;
    public int[] m;
    public boolean n;
    public int o;
    public int p;
    public float q;
    public k3a r;
    public int s;
    public ao6 t;
    public boolean u;
    public final float[] v;
    public final dg2 w;

    public xf2(dg2 dg2Var, boolean z) {
        this.w = dg2Var;
        ImageReceiver imageReceiver = new ImageReceiver(dg2Var);
        this.b = imageReceiver;
        this.c = new le0((z6c) null);
        this.d = new RectF();
        this.e = new t71(dg2Var);
        this.v = new float[8];
        this.a = z;
        imageReceiver.p0(cn.M(16.0f) / 2);
        if (dg2Var.R0) {
            imageReceiver.H();
        }
    }

    public final void a(java.lang.String r19, org.telegram.tgnet.TLObject r20, java.lang.CharSequence r21, android.text.TextPaint r22, java.lang.CharSequence r23, int r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf2.a(java.lang.String, org.telegram.tgnet.TLObject, java.lang.CharSequence, android.text.TextPaint, java.lang.CharSequence, int, boolean):void");
    }
}
