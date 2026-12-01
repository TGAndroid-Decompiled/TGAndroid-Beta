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
public final class yv3 extends tb9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final bw3 f;

    public yv3(bw3 bw3Var, Context context) {
        this.f = bw3Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        bw3 bw3Var = this.f;
        if (i == bw3Var.h) {
            return 1;
        }
        if (i == bw3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        bw3 bw3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    ag5 ag5Var = (ag5) view;
                    Long l = (Long) bw3Var.e.get(i - bw3Var.n);
                    long longValue = l.longValue();
                    if (bh3.D(longValue)) {
                        TLRPC.User X1 = bw3Var.getMessagesController().X1(l);
                        if (i == bw3Var.r - 1) {
                            z = false;
                        }
                        ag5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = bw3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == bw3Var.r - 1) {
                        z = false;
                    }
                    ag5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            xpb xpbVar = (xpb) view;
            xpbVar.g(-1, etb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232579);
                this.e = context.getResources().getDrawable(2131232580);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = etb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cub.x(xpbVar, drawable, i3, null, mode);
            cub.x(xpbVar, drawable2, etb.k7, null, mode);
            co2 co2Var = new co2(drawable, drawable2);
            String M02 = ue6.M0(2131745386, null);
            if (bw3Var.n == -1) {
                z = false;
            }
            xpbVar.p(M02, co2Var, z);
            xpbVar.getImageView().setPadding(0, gl.M(7.0f), 0, 0);
            return;
        }
        nqb nqbVar = (nqb) view;
        if (i == bw3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = bw3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) ue6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) ue6.M0(2131751168, null));
            }
            if (wja.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) gl.T2(ue6.M0(2131742419, null)));
            }
            nqbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        aw3 aw3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout ag5Var = new ag5(context, 0, 0, false);
                    ImageView k = nf4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    ag5Var.setTag(2131296587, k);
                    if (ue6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    ag5Var.addView(k, vxe.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, ag5Var, (byte) 2));
                    cub.s(k, etb.b9, null, PorterDuff.Mode.MULTIPLY);
                    aw3Var = ag5Var;
                } else {
                    bw3 bw3Var = this.f;
                    aw3 aw3Var2 = new aw3(bw3Var, context);
                    bw3Var.f = aw3Var2;
                    aw3Var = aw3Var2;
                }
            } else {
                FrameLayout xpbVar = new xpb(context);
                cub.h(etb.d6, null, xpbVar);
                aw3Var = xpbVar;
            }
        } else {
            FrameLayout nqbVar = new nqb(context);
            cub.Z(nqbVar, context, 2131231236, etb.b7);
            aw3Var = nqbVar;
        }
        return new zc9(aw3Var);
    }

    @Override
    public final void y(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        cub.h(etb.d6, null, zc9Var.a);
    }
}
