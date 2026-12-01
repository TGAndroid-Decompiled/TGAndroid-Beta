package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class zv3 extends sb9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final cw3 f;

    public zv3(cw3 cw3Var, Context context) {
        this.f = cw3Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f.w;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        cw3 cw3Var = this.f;
        if (i == cw3Var.h) {
            return 1;
        }
        if (i == cw3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        cw3 cw3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    bg5 bg5Var = (bg5) view;
                    Long l = (Long) cw3Var.e.get(i - cw3Var.n);
                    long longValue = l.longValue();
                    if (bh3.D(longValue)) {
                        TLRPC.User X1 = cw3Var.getMessagesController().X1(l);
                        if (i == cw3Var.r - 1) {
                            z = false;
                        }
                        bg5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = cw3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == cw3Var.r - 1) {
                        z = false;
                    }
                    bg5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            vpb vpbVar = (vpb) view;
            vpbVar.g(-1, ctb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232578);
                this.e = context.getResources().getDrawable(2131232579);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = ctb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            aub.x(vpbVar, drawable, i3, null, mode);
            aub.x(vpbVar, drawable2, ctb.k7, null, mode);
            co2 co2Var = new co2(drawable, drawable2);
            String M02 = ve6.M0(2131745388, null);
            if (cw3Var.n == -1) {
                z = false;
            }
            vpbVar.p(M02, co2Var, z);
            vpbVar.getImageView().setPadding(0, gl.M(7.0f), 0, 0);
            return;
        }
        lqb lqbVar = (lqb) view;
        if (i == cw3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = cw3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) ve6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) ve6.M0(2131751168, null));
            }
            if (vja.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) gl.T2(ve6.M0(2131742421, null)));
            }
            lqbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        bw3 bw3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout bg5Var = new bg5(context, 0, 0, false);
                    ImageView k = of4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    bg5Var.setTag(2131296587, k);
                    if (ve6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    bg5Var.addView(k, uxe.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, bg5Var, (byte) 2));
                    aub.s(k, ctb.b9, null, PorterDuff.Mode.MULTIPLY);
                    bw3Var = bg5Var;
                } else {
                    cw3 cw3Var = this.f;
                    bw3 bw3Var2 = new bw3(cw3Var, context);
                    cw3Var.f = bw3Var2;
                    bw3Var = bw3Var2;
                }
            } else {
                FrameLayout vpbVar = new vpb(context);
                aub.h(ctb.d6, null, vpbVar);
                bw3Var = vpbVar;
            }
        } else {
            FrameLayout lqbVar = new lqb(context);
            aub.Z(lqbVar, context, 2131231236, ctb.b7);
            bw3Var = lqbVar;
        }
        return new yc9(bw3Var);
    }

    @Override
    public final void y(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        aub.h(ctb.d6, null, yc9Var.a);
    }
}
