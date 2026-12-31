package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class wbb extends FrameLayout implements wm4 {
    public final vbb a;
    public final FrameLayout b;
    public final TextView c;
    public final FrameLayout d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public float n;
    public float r;
    public int s;
    public ValueAnimator w;
    public yjf x;
    public yjf y;

    public wbb(Activity activity) {
        super(activity);
        vbb vbbVar = new vbb(this, activity);
        this.a = vbbVar;
        vbbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(-1);
        textView.setText(rf6.M0(2131744045, null));
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        vbbVar.addView(frameLayout, g2i.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final wbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wbb wbbVar = this.b;
                switch (b) {
                    case 0:
                        wbbVar.b(-1);
                        return;
                    case 1:
                        wbbVar.b(0);
                        return;
                    default:
                        wbbVar.b(1);
                        return;
                }
            }
        });
        u8i.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setTextColor(-1);
        textView2.setText(rf6.M0(2131743999, null));
        frameLayout2.addView(textView2, g2i.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        vbbVar.addView(frameLayout2, g2i.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final wbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wbb wbbVar = this.b;
                switch (b) {
                    case 0:
                        wbbVar.b(-1);
                        return;
                    case 1:
                        wbbVar.b(0);
                        return;
                    default:
                        wbbVar.b(1);
                        return;
                }
            }
        });
        u8i.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setTextColor(-1);
        textView3.setText(rf6.M0(2131743864, null));
        frameLayout3.addView(textView3, g2i.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        vbbVar.addView(frameLayout3, g2i.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final wbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wbb wbbVar = this.b;
                switch (b) {
                    case 0:
                        wbbVar.b(-1);
                        return;
                    case 1:
                        wbbVar.b(0);
                        return;
                    default:
                        wbbVar.b(1);
                        return;
                }
            }
        });
        u8i.a(frameLayout3);
        addView(vbbVar, g2i.e(-2, -1, 113));
    }

    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, i);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new fbb(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(t43.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            yjf yjfVar = this.x;
            if (yjfVar != null) {
                yjfVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((ldb) this).H.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(en2.f(f, -1, -16777216));
        this.e.setTextColor(en2.f(f, -1, -16777216));
        this.h.setTextColor(en2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(yjf yjfVar) {
        this.x = yjfVar;
    }

    public void setOnSwitchingModeListener(yjf yjfVar) {
        this.y = yjfVar;
    }
}
