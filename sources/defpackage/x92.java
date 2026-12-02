package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class x92 extends fg0 implements ptb {
    public int E;
    public final ImageView s;
    public w92 w;
    public TLRPC.Chat x;
    public boolean y;

    public x92(Context context, stb stbVar) {
        super(context, stbVar);
        int i;
        float f;
        float f2;
        float f3;
        this.d.setTypeface(ol.o());
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int w0 = xtb.w0(null, xtb.Mi, false);
        this.E = w0;
        imageView.setBackground(xtb.f0(w0, 1, -1));
        imageView.setImageResource(2131232581);
        vub.s(imageView, xtb.m6, null, PorterDuff.Mode.MULTIPLY);
        imageView.setContentDescription(pf6.M0(2131751555, null));
        boolean z = pf6.a0;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        int i2 = i | 17;
        if (z) {
            f = 3.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 3.0f;
        }
        addView(imageView, tye.d(48, 50.0f, i2, f, 0.0f, f2, 0.0f));
        cg0 cg0Var = this.d;
        if (pf6.a0) {
            f3 = 24.0f;
        } else {
            f3 = 0.0f;
        }
        cg0Var.setPadding(ol.M(f3), 0, ol.M(pf6.a0 ? 0.0f : 24.0f), 0);
    }

    public final void f(TLRPC.Chat chat, int i, boolean z, int i2) {
        String str;
        int i3;
        String M0;
        String str2;
        this.y = z;
        this.x = chat;
        oc0 oc0Var = this.b;
        oc0Var.p(chat);
        int M = ol.M(20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(chat, oc0Var);
        String str3 = chat.title;
        cg0 cg0Var = this.d;
        cg0Var.k(sx3.m(str3, cg0Var.getPaint().getFontMetricsInt(), false, null, 0));
        boolean V = ne2.V(chat);
        if (z) {
            if (i2 >= 1) {
                if (V) {
                    str2 = "Subscribers";
                } else {
                    str2 = "Members";
                }
                M0 = pf6.G(i2, str2, new Object[0]);
            } else {
                if (V) {
                    i3 = 2131751347;
                } else {
                    i3 = 2131754872;
                }
                M0 = pf6.M0(i3, null);
            }
            setSubtitle(M0);
        } else {
            if (V) {
                str = "BoostingChannelWillReceiveBoost";
            } else {
                str = "BoostingGroupWillReceiveBoost";
            }
            setSubtitle(pf6.G(i, str, new Object[0]));
        }
        vub.W(this.e, xtb.r5, this.a);
        setDivider(true);
        ImageView imageView = this.s;
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        imageView.setOnClickListener(new rc1(this, chat, (byte) 14));
    }

    public TLRPC.Chat getChat() {
        return this.x;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }

    public void setChatDeleteListener(w92 w92Var) {
        this.w = w92Var;
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = xtb.w0(null, xtb.Mi, false);
            ImageView imageView = this.s;
            if (imageView != null && w0 != this.E) {
                this.E = w0;
                xtb.F1(imageView.getBackground(), w0, true);
                imageView.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
