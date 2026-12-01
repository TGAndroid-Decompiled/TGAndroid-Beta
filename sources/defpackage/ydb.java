package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class ydb extends FrameLayout implements pm4 {
    public final xdb a;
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
    public shc x;
    public shc y;

    public ydb(Activity activity) {
        super(activity);
        xdb xdbVar = new xdb(this, activity);
        this.a = xdbVar;
        xdbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131744277, null));
        frameLayout.addView(textView, uxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xdbVar.addView(frameLayout, uxe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ydb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ydb ydbVar = this.b;
                switch (b) {
                    case 0:
                        ydbVar.b(-1);
                        return;
                    case 1:
                        ydbVar.b(0);
                        return;
                    default:
                        ydbVar.b(1);
                        return;
                }
            }
        });
        f4f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setTextColor(-1);
        textView2.setText(ve6.M0(2131744231, null));
        frameLayout2.addView(textView2, uxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xdbVar.addView(frameLayout2, uxe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final ydb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ydb ydbVar = this.b;
                switch (b) {
                    case 0:
                        ydbVar.b(-1);
                        return;
                    case 1:
                        ydbVar.b(0);
                        return;
                    default:
                        ydbVar.b(1);
                        return;
                }
            }
        });
        f4f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setTextColor(-1);
        textView3.setText(ve6.M0(2131744096, null));
        frameLayout3.addView(textView3, uxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        xdbVar.addView(frameLayout3, uxe.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final ydb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ydb ydbVar = this.b;
                switch (b) {
                    case 0:
                        ydbVar.b(-1);
                        return;
                    case 1:
                        ydbVar.b(0);
                        return;
                    default:
                        ydbVar.b(1);
                        return;
                }
            }
        });
        f4f.a(frameLayout3);
        addView(xdbVar, uxe.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new mia(this, (byte) 21));
        this.w.setDuration(320L);
        this.w.setInterpolator(q53.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            shc shcVar = this.x;
            if (shcVar != null) {
                shcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((rfb) this).E.H()) {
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
        this.c.setTextColor(yn2.f(f, -1, -16777216));
        this.e.setTextColor(yn2.f(f, -1, -16777216));
        this.h.setTextColor(yn2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(shc shcVar) {
        this.x = shcVar;
    }

    public void setOnSwitchingModeListener(shc shcVar) {
        this.y = shcVar;
    }
}
