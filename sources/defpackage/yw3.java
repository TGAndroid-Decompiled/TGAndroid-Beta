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
public final class yw3 extends be9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final bx3 f;

    public yw3(bx3 bx3Var, Context context) {
        this.f = bx3Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        bx3 bx3Var = this.f;
        if (i == bx3Var.h) {
            return 1;
        }
        if (i == bx3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        bx3 bx3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    jh5 jh5Var = (jh5) view;
                    Long l = (Long) bx3Var.e.get(i - bx3Var.n);
                    long longValue = l.longValue();
                    if (ai3.D(longValue)) {
                        TLRPC.User X1 = bx3Var.getMessagesController().X1(l);
                        if (i == bx3Var.r - 1) {
                            z = false;
                        }
                        jh5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = bx3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == bx3Var.r - 1) {
                        z = false;
                    }
                    jh5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            ksb ksbVar = (ksb) view;
            ksbVar.g(-1, svb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232583);
                this.e = context.getResources().getDrawable(2131232584);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = svb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.x(ksbVar, drawable, i3, null, mode);
            qwb.x(ksbVar, drawable2, svb.k7, null, mode);
            uo2 uo2Var = new uo2(drawable, drawable2);
            String M02 = fg6.M0(2131745341, null);
            if (bx3Var.n == -1) {
                z = false;
            }
            ksbVar.p(M02, uo2Var, z);
            ksbVar.getImageView().setPadding(0, ul.M(7.0f), 0, 0);
            return;
        }
        atb atbVar = (atb) view;
        if (i == bx3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = bx3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) fg6.M0(2131751170, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) fg6.M0(2131751169, null));
            }
            if (fma.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ul.U2(fg6.M0(2131742371, null)));
            }
            atbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ax3 ax3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout jh5Var = new jh5(context, 0, 0, false);
                    ImageView k = xg4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    jh5Var.setTag(2131296587, k);
                    if (fg6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    jh5Var.addView(k, n0f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, jh5Var, (byte) 2));
                    qwb.s(k, svb.b9, null, PorterDuff.Mode.MULTIPLY);
                    ax3Var = jh5Var;
                } else {
                    bx3 bx3Var = this.f;
                    ax3 ax3Var2 = new ax3(bx3Var, context);
                    bx3Var.f = ax3Var2;
                    ax3Var = ax3Var2;
                }
            } else {
                FrameLayout ksbVar = new ksb(context);
                qwb.h(svb.d6, null, ksbVar);
                ax3Var = ksbVar;
            }
        } else {
            FrameLayout atbVar = new atb(context);
            qwb.Z(atbVar, context, 2131231236, svb.b7);
            ax3Var = atbVar;
        }
        return new ef9(ax3Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        qwb.h(svb.d6, null, ef9Var.a);
    }
}
