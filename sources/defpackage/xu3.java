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
public final class xu3 extends k99 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final av3 f;

    public xu3(av3 av3Var, Context context) {
        this.f = av3Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        av3 av3Var = this.f;
        if (i == av3Var.h) {
            return 1;
        }
        if (i == av3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        av3 av3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    zd5 zd5Var = (zd5) view;
                    Long l = (Long) av3Var.e.get(i - av3Var.n);
                    long longValue = l.longValue();
                    if (fg3.D(longValue)) {
                        TLRPC.User X1 = av3Var.getMessagesController().X1(l);
                        if (i == av3Var.r - 1) {
                            z = false;
                        }
                        zd5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = av3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == av3Var.r - 1) {
                        z = false;
                    }
                    zd5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            hnb hnbVar = (hnb) view;
            hnbVar.g(-1, pqb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232578);
                this.e = context.getResources().getDrawable(2131232579);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = pqb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.x(hnbVar, drawable, i3, null, mode);
            nrb.x(hnbVar, drawable2, pqb.k7, null, mode);
            in2 in2Var = new in2(drawable, drawable2);
            String M02 = sc6.M0(2131745388, null);
            if (av3Var.n == -1) {
                z = false;
            }
            hnbVar.p(M02, in2Var, z);
            hnbVar.getImageView().setPadding(0, gl.M(7.0f), 0, 0);
            return;
        }
        xnb xnbVar = (xnb) view;
        if (i == av3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = av3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) sc6.M0(2131751169, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) sc6.M0(2131751168, null));
            }
            if (kha.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) gl.T2(sc6.M0(2131742494, null)));
            }
            xnbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        zu3 zu3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout zd5Var = new zd5(context, 0, 0, false);
                    ImageView k = me4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    zd5Var.setTag(2131296587, k);
                    if (sc6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    zd5Var.addView(k, que.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, zd5Var, (byte) 2));
                    nrb.s(k, pqb.b9, null, PorterDuff.Mode.MULTIPLY);
                    zu3Var = zd5Var;
                } else {
                    av3 av3Var = this.f;
                    zu3 zu3Var2 = new zu3(av3Var, context);
                    av3Var.f = zu3Var2;
                    zu3Var = zu3Var2;
                }
            } else {
                FrameLayout hnbVar = new hnb(context);
                nrb.h(pqb.d6, null, hnbVar);
                zu3Var = hnbVar;
            }
        } else {
            FrameLayout xnbVar = new xnb(context);
            nrb.Z(xnbVar, context, 2131231236, pqb.b7);
            zu3Var = xnbVar;
        }
        return new na9(zu3Var);
    }

    @Override
    public final void y(na9 na9Var) {
        int i = na9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        nrb.h(pqb.d6, null, na9Var.a);
    }
}
