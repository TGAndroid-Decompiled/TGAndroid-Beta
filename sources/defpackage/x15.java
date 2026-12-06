package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class x15 extends ric {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final e03 h0;

    public x15(Context context) {
        super(context, 0, 0, false);
        int i;
        int i2;
        this.h0 = new e03(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(svb.w0(svb.G6, this.E));
        this.c0.setTypeface(ul.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, n0f.c(22.0f, -2));
        this.d0.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = fg6.a0;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        int i3 = i | 48;
        if (z) {
            i2 = 9;
        } else {
            i2 = 0;
        }
        addView(frameLayout, n0f.d(-2, -2.0f, i3, i2, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        uc0 uc0Var = this.F;
        if (i == 12) {
            uc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            uc0Var.h(-10703110, -12481584);
        } else {
            uc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        int i;
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        int i2 = 0;
        tta ttaVar = this.b;
        if (!z && !boost.giveaway) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            int i3 = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            pc0 pc0Var = this.a;
            uc0 uc0Var = this.F;
            if (i4 > 0) {
                ttaVar.l(fg6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                uc0Var.f(26);
                pc0Var.g(null, uc0Var);
                ttaVar.i(null);
            } else if (boost.unclaimed) {
                ttaVar.l(fg6.M0(2131753163, null), false);
                uc0Var.f(18);
                setAvatarColorByMonths(i3);
                pc0Var.g(null, uc0Var);
                ttaVar.i(null);
            } else if (boost.user_id == -1) {
                ttaVar.l(fg6.M0(2131753164, null), false);
                uc0Var.f(19);
                setAvatarColorByMonths(i3);
                pc0Var.g(null, uc0Var);
                ttaVar.i(null);
            }
            String format = fg6.D0().n0().format(new Date(boost.expires * 1000));
            int i5 = (boost.stars > 0L ? 1 : (boost.stars == 0L ? 0 : -1));
            tta ttaVar2 = this.c;
            if (i5 > 0) {
                ttaVar2.l(fg6.a0(null, null, 2131753230, format), false);
            } else {
                ttaVar2.l(fg6.a0(null, null, 2131753510, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(2131231954);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(ul.M(4.0f));
                textView.setText(fg6.M0(2131753487, null));
                frameLayout.setBackground(svb.c0(ul.M(12.0f), ul.M(12.0f), svb.r1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(2131231960);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(ul.M(4.0f));
                textView.setText(fg6.M0(2131753478, null));
                frameLayout.setBackground(svb.c0(ul.M(12.0f), ul.M(12.0f), svb.r1(0.2f, -13397548)));
            }
        }
        int i6 = boost.multiplier;
        if (i6 > 0) {
            String valueOf = String.valueOf(i6);
            e03 e03Var = this.h0;
            e03Var.c = valueOf;
            e03Var.e = e03Var.b.measureText(valueOf);
            e03Var.invalidateSelf();
            ttaVar.i(e03Var);
        } else {
            ttaVar.i(null);
        }
        if (frameLayout.getVisibility() == 0) {
            int M = ul.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            if (fg6.a0) {
                i = M;
            } else {
                i = 0;
            }
            int paddingTop = ttaVar.getPaddingTop();
            if (!fg6.a0) {
                i2 = M;
            }
            ttaVar.setPadding(i, paddingTop, i2, ttaVar.getPaddingBottom());
            return;
        }
        ttaVar.setPadding(0, ttaVar.getPaddingTop(), 0, ttaVar.getPaddingBottom());
    }
}
