package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class w33 extends FrameLayout {
    public boolean E;
    public final ffb a;
    public final mm b;
    public final mm c;
    public final v33 d;
    public final FrameLayout e;
    public final t33 f;
    public final e43 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final f43 x;
    public zbb y;

    public w33(Context context, ffb ffbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = ffbVar;
        v33 v33Var = new v33(this, context);
        this.d = v33Var;
        v43 v43Var = v43.h;
        this.b = new mm(v33Var, 0L, 320L, v43Var);
        this.c = new mm(this, 0L, 360L, v43Var);
        t33 t33Var = new t33(this, context, (byte) 0);
        this.f = t33Var;
        t33Var.setListener(new pdd(this, (byte) 23));
        addView(t33Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, rwe.e(-1, -1, 119));
        e43 e43Var = new e43(context);
        this.h = e43Var;
        e43Var.setListener(new u33(this, (byte) 0));
        frameLayout.addView(e43Var, rwe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, rwe.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ls2.s(textView, 1, 14.0f);
        textView.setBackground(xrb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131752562, null));
        textView.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        frameLayout2.addView(textView, rwe.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final w33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w33 w33Var = this.b;
                switch (b) {
                    case 0:
                        ((bfb) w33Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        w33Var.f.l(true);
                        e43 e43Var2 = w33Var.h;
                        e43Var2.setRotated(false);
                        e43Var2.setMirrored(false);
                        e43Var2.b(0.0f);
                        w33Var.d.invalidate();
                        return;
                    default:
                        zbb zbbVar = w33Var.y;
                        if (zbbVar != null) {
                            zbbVar.m0 = new mq6();
                            w33Var.f.a(w33Var.y.m0);
                            zbb zbbVar2 = w33Var.y;
                            zbbVar2.m0.z = zbbVar2.Q;
                        }
                        ((bfb) w33Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setBackground(xrb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(xd6.M0(2131751653, null));
        textView2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        frameLayout2.addView(textView2, rwe.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final w33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w33 w33Var = this.b;
                switch (b) {
                    case 0:
                        ((bfb) w33Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        w33Var.f.l(true);
                        e43 e43Var2 = w33Var.h;
                        e43Var2.setRotated(false);
                        e43Var2.setMirrored(false);
                        e43Var2.b(0.0f);
                        w33Var.d.invalidate();
                        return;
                    default:
                        zbb zbbVar = w33Var.y;
                        if (zbbVar != null) {
                            zbbVar.m0 = new mq6();
                            w33Var.f.a(w33Var.y.m0);
                            zbb zbbVar2 = w33Var.y;
                            zbbVar2.m0.z = zbbVar2.Q;
                        }
                        ((bfb) w33Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hl.o());
        textView3.setBackground(xrb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(xd6.M0(2131744334, null));
        textView3.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        frameLayout2.addView(textView3, rwe.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final w33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w33 w33Var = this.b;
                switch (b) {
                    case 0:
                        ((bfb) w33Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        w33Var.f.l(true);
                        e43 e43Var2 = w33Var.h;
                        e43Var2.setRotated(false);
                        e43Var2.setMirrored(false);
                        e43Var2.b(0.0f);
                        w33Var.d.invalidate();
                        return;
                    default:
                        zbb zbbVar = w33Var.y;
                        if (zbbVar != null) {
                            zbbVar.m0 = new mq6();
                            w33Var.f.a(w33Var.y.m0);
                            zbb zbbVar2 = w33Var.y;
                            zbbVar2.m0.z = zbbVar2.Q;
                        }
                        ((bfb) w33Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        zbb zbbVar = this.y;
        if (zbbVar == null) {
            return 1;
        }
        int i = zbbVar.Q;
        ffb ffbVar = this.a;
        if (i != 90 && i != 270) {
            return ffbVar.getContentHeight();
        }
        return ffbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        zbb zbbVar = this.y;
        if (zbbVar == null) {
            return 1;
        }
        int i = zbbVar.Q;
        ffb ffbVar = this.a;
        if (i != 90 && i != 270) {
            return ffbVar.getContentWidth();
        }
        return ffbVar.getContentHeight();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.r;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.setBottomPadding(hl.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        v33 v33Var = this.d;
        v33Var.setAlpha(f);
        v33Var.invalidate();
        t33 t33Var = this.f;
        CropAreaView cropAreaView = t33Var.a;
        CropAreaView cropAreaView2 = t33Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(zbb zbbVar) {
        f43 f43Var;
        boolean z;
        if (zbbVar == null) {
            return;
        }
        this.y = zbbVar;
        this.E = false;
        t33 t33Var = this.f;
        t33Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        ffb ffbVar = this.a;
        ffbVar.getLocationOnScreen(iArr);
        mq6 mq6Var = zbbVar.m0;
        if (mq6Var == null) {
            mq6Var = null;
        }
        t33Var.p(zbbVar.Q, this.x, mq6Var);
        float rotation = t33Var.getRotation();
        e43 e43Var = this.h;
        e43Var.setRotation(rotation);
        mm mmVar = this.b;
        if (mq6Var != null) {
            e43Var.b(mq6Var.d);
            if (mq6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            e43Var.setRotated(z);
            e43Var.setMirrored(mq6Var.l);
            mmVar.f(mq6Var.l, false);
        } else {
            e43Var.b(0.0f);
            e43Var.setRotated(false);
            e43Var.setMirrored(false);
            mmVar.getClass();
            mmVar.e(false, 0.0f);
        }
        t33Var.r(false);
        this.c.e(true, f43Var.i);
        v33 v33Var = this.d;
        v33Var.setVisibility(0);
        v33Var.invalidate();
        ffbVar.setCropEditorDrawing(this);
    }
}
