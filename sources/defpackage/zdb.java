package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class zdb extends FrameLayout implements om4 {
    public final ydb a;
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
    public vhc x;
    public vhc y;

    public zdb(Activity activity) {
        super(activity);
        ydb ydbVar = new ydb(this, activity);
        this.a = ydbVar;
        ydbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131744272, null));
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ydbVar.addView(frameLayout, vxe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final zdb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zdb zdbVar = this.b;
                switch (b) {
                    case 0:
                        zdbVar.b(-1);
                        return;
                    case 1:
                        zdbVar.b(0);
                        return;
                    default:
                        zdbVar.b(1);
                        return;
                }
            }
        });
        g4f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setTextColor(-1);
        textView2.setText(ue6.M0(2131744226, null));
        frameLayout2.addView(textView2, vxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ydbVar.addView(frameLayout2, vxe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final zdb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zdb zdbVar = this.b;
                switch (b) {
                    case 0:
                        zdbVar.b(-1);
                        return;
                    case 1:
                        zdbVar.b(0);
                        return;
                    default:
                        zdbVar.b(1);
                        return;
                }
            }
        });
        g4f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setTextColor(-1);
        textView3.setText(ue6.M0(2131744091, null));
        frameLayout3.addView(textView3, vxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ydbVar.addView(frameLayout3, vxe.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final zdb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zdb zdbVar = this.b;
                switch (b) {
                    case 0:
                        zdbVar.b(-1);
                        return;
                    case 1:
                        zdbVar.b(0);
                        return;
                    default:
                        zdbVar.b(1);
                        return;
                }
            }
        });
        g4f.a(frameLayout3);
        addView(ydbVar, vxe.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new nia(this, (byte) 21));
        this.w.setDuration(320L);
        this.w.setInterpolator(q53.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            vhc vhcVar = this.x;
            if (vhcVar != null) {
                vhcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((sfb) this).E.H()) {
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

    public void setOnSwitchModeListener(vhc vhcVar) {
        this.x = vhcVar;
    }

    public void setOnSwitchingModeListener(vhc vhcVar) {
        this.y = vhcVar;
    }
}
