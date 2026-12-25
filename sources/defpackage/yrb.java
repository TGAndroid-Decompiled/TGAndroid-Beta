package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class yrb extends FrameLayout implements kt4 {
    public final xrb a;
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
    public cxc x;
    public cxc y;

    public yrb(Activity activity) {
        super(activity);
        xrb xrbVar = new xrb(this, activity);
        this.a = xrbVar;
        xrbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131744081, null));
        frameLayout.addView(textView, eff.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xrbVar.addView(frameLayout, eff.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final yrb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yrb yrbVar = this.b;
                switch (b) {
                    case 0:
                        yrbVar.b(-1);
                        return;
                    case 1:
                        yrbVar.b(0);
                        return;
                    default:
                        yrbVar.b(1);
                        return;
                }
            }
        });
        slf.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setTextColor(-1);
        textView2.setText(uo6.M0(2131744035, null));
        frameLayout2.addView(textView2, eff.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xrbVar.addView(frameLayout2, eff.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final yrb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yrb yrbVar = this.b;
                switch (b) {
                    case 0:
                        yrbVar.b(-1);
                        return;
                    case 1:
                        yrbVar.b(0);
                        return;
                    default:
                        yrbVar.b(1);
                        return;
                }
            }
        });
        slf.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setTextColor(-1);
        textView3.setText(uo6.M0(2131743900, null));
        frameLayout3.addView(textView3, eff.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xrbVar.addView(frameLayout3, eff.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final yrb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yrb yrbVar = this.b;
                switch (b) {
                    case 0:
                        yrbVar.b(-1);
                        return;
                    case 1:
                        yrbVar.b(0);
                        return;
                    default:
                        yrbVar.b(1);
                        return;
                }
            }
        });
        slf.a(frameLayout3);
        addView(xrbVar, eff.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new grb(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(k93.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            cxc cxcVar = this.x;
            if (cxcVar != null) {
                cxcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((rtb) this).H.H()) {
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
        this.c.setTextColor(mr2.f(f, -1, -16777216));
        this.e.setTextColor(mr2.f(f, -1, -16777216));
        this.h.setTextColor(mr2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(cxc cxcVar) {
        this.x = cxcVar;
    }

    public void setOnSwitchingModeListener(cxc cxcVar) {
        this.y = cxcVar;
    }
}
