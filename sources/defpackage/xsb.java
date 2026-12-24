package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class xsb extends FrameLayout implements mt4 {
    public final wsb a;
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
    public kyc x;
    public kyc y;

    public xsb(Activity activity) {
        super(activity);
        wsb wsbVar = new wsb(this, activity);
        this.a = wsbVar;
        wsbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(-1);
        textView.setText(xo6.M0(2131744078, null));
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        wsbVar.addView(frameLayout, mgf.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final xsb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xsb xsbVar = this.b;
                switch (b) {
                    case 0:
                        xsbVar.b(-1);
                        return;
                    case 1:
                        xsbVar.b(0);
                        return;
                    default:
                        xsbVar.b(1);
                        return;
                }
            }
        });
        anf.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setTextColor(-1);
        textView2.setText(xo6.M0(2131744032, null));
        frameLayout2.addView(textView2, mgf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        wsbVar.addView(frameLayout2, mgf.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final xsb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xsb xsbVar = this.b;
                switch (b) {
                    case 0:
                        xsbVar.b(-1);
                        return;
                    case 1:
                        xsbVar.b(0);
                        return;
                    default:
                        xsbVar.b(1);
                        return;
                }
            }
        });
        anf.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setTextColor(-1);
        textView3.setText(xo6.M0(2131743897, null));
        frameLayout3.addView(textView3, mgf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        wsbVar.addView(frameLayout3, mgf.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final xsb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xsb xsbVar = this.b;
                switch (b) {
                    case 0:
                        xsbVar.b(-1);
                        return;
                    case 1:
                        xsbVar.b(0);
                        return;
                    default:
                        xsbVar.b(1);
                        return;
                }
            }
        });
        anf.a(frameLayout3);
        addView(wsbVar, mgf.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new usb(this, (byte) 0));
        this.w.setDuration(320L);
        this.w.setInterpolator(m93.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            kyc kycVar = this.x;
            if (kycVar != null) {
                kycVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((pub) this).H.H()) {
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
        this.c.setTextColor(or2.f(f, -1, -16777216));
        this.e.setTextColor(or2.f(f, -1, -16777216));
        this.h.setTextColor(or2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(kyc kycVar) {
        this.x = kycVar;
    }

    public void setOnSwitchingModeListener(kyc kycVar) {
        this.y = kycVar;
    }
}
