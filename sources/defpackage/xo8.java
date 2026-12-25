package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.RadioButton;
public final class xo8 extends FrameLayout implements lo4, qub {
    public final boolean A0;
    public final boolean B0;
    public byte C0;
    public final ImageView D0;
    public final ImageView E0;
    public final ImageView F0;
    public final Bitmap G0;
    public final int H;
    public final Bitmap H0;
    public final int I;
    public final Rect I0;
    public final int J;
    public final Matrix J0;
    public float K;
    public final Paint K0;
    public float L;
    public final int L0;
    public float M;
    public final z6c M0;
    public float N;
    public int N0;
    public float O;
    public int O0;
    public float P;
    public float Q;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public boolean a;
    public int a0;
    public final boolean b;
    public float b0;
    public final int c;
    public boolean c0;
    public final int d;
    public final w35 d0;
    public final int e;
    public float e0;
    public final int f;
    public PointF f0;
    public float g0;
    public final int h;
    public float h0;
    public n17 i0;
    public final FrameLayout j0;
    public final TextView k0;
    public final TextView l0;
    public final TextureView m0;
    public final int n;
    public final boolean n0;
    public final boolean o0;
    public io4 p0;
    public final wo8 q0;
    public final int r;
    public final FrameLayout r0;
    public final int s;
    public final mo8 s0;
    public final oo8 t0;
    public final TextView u0;
    public final TextView v0;
    public final int w;
    public final TextView w0;
    public final int x;
    public final FrameLayout x0;
    public final int y;
    public final RadioButton[] y0;
    public final kd8 z0;

    public xo8(Context context, xyc xycVar, Bitmap bitmap, Bitmap bitmap2, int i, n17 n17Var, kd8 kd8Var, int i2, boolean z, boolean z2, so0 so0Var, final z6c z6cVar) {
        super(context);
        ?? r13;
        w35 w35Var;
        this.y0 = new RadioButton[4];
        this.I0 = new Rect();
        this.J0 = new Matrix();
        this.K0 = new Paint(2);
        this.o0 = z2;
        this.M0 = z6cVar;
        boolean z3 = context instanceof BubbleActivity;
        this.B0 = z3;
        this.z0 = kd8Var;
        this.A0 = z;
        this.J = 0;
        if (i2 == 1) {
            this.J = 1;
            this.n = 0;
            r13 = 1;
        } else {
            if (i2 == 0) {
                this.n = -1;
            }
            r13 = 0;
        }
        this.b = r13;
        this.c = r13 + 1;
        this.d = r13 + 2;
        this.e = r13 + 3;
        this.f = r13 + 4;
        this.h = r13 + 5;
        this.r = r13 + 6;
        this.s = r13 + 7;
        int i3 = r13 + 9;
        this.J = i3;
        this.w = r13 + 8;
        if (i2 == 2) {
            int i4 = r13 + 10;
            this.J = i4;
            this.n = i3;
            i3 = i4;
        }
        if (xycVar == null) {
            int i5 = i3 + 1;
            this.J = i5;
            this.x = i3;
            i3 = i5;
        } else {
            this.x = -1;
        }
        this.y = i3;
        this.H = i3 + 1;
        this.J = i3 + 3;
        this.I = i3 + 2;
        if (n17Var != null) {
            this.K = n17Var.a;
            this.Q = n17Var.b;
            this.L = n17Var.c;
            this.M = n17Var.d;
            this.N = n17Var.e;
            this.O = n17Var.f;
            this.P = n17Var.g;
            this.R = n17Var.h;
            this.S = n17Var.i;
            this.T = n17Var.j;
            this.U = n17Var.k;
            this.V = n17Var.l;
            this.W = n17Var.m;
            this.a0 = n17Var.n;
            this.b0 = n17Var.o;
            w35Var = n17Var.p;
            this.d0 = w35Var;
            this.e0 = n17Var.q;
            this.f0 = n17Var.r;
            this.g0 = n17Var.s;
            this.c0 = n17Var.a();
            this.h0 = n17Var.t;
            this.i0 = n17Var;
        } else {
            w35Var = new w35();
            this.d0 = w35Var;
            this.e0 = 0.35f;
            this.f0 = new PointF(0.5f, 0.5f);
            this.g0 = 0.15f;
            this.h0 = 1.5707964f;
            this.c0 = true;
        }
        this.G0 = bitmap;
        this.H0 = bitmap2;
        this.L0 = i;
        if (xycVar != null) {
            this.m0 = xycVar;
            xycVar.setDelegate(new po8(this));
        } else {
            this.n0 = true;
            l36 l36Var = new l36((byte) 1, context, this);
            this.m0 = l36Var;
            if (z2) {
                addView(l36Var, eff.e(-1, -1, 51));
            }
            l36Var.setVisibility(4);
            l36Var.setSurfaceTextureListener(new so8(this, z2, so0Var));
        }
        ?? frameLayout = new FrameLayout(context);
        frameLayout.a = new PointF();
        frameLayout.d = new Object();
        frameLayout.e = new PointF(0.5f, 0.5f);
        frameLayout.f = 0.15f;
        frameLayout.h = 0.35f;
        frameLayout.r = new RectF();
        frameLayout.y = 1.0f;
        frameLayout.J = true;
        Paint paint = new Paint(1);
        frameLayout.M = paint;
        Paint paint2 = new Paint(1);
        frameLayout.N = paint2;
        frameLayout.setWillNotDraw(false);
        paint.setColor(-1);
        paint2.setColor(-1);
        paint2.setStrokeWidth(cn.M(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        frameLayout.O = z3;
        this.s0 = frameLayout;
        frameLayout.setVisibility(4);
        if (z2) {
            addView((View) frameLayout, eff.e(-1, -1, 51));
        }
        frameLayout.setDelegate(new po8(this));
        oo8 oo8Var = new oo8(context, w35Var);
        this.t0 = oo8Var;
        oo8Var.setDelegate(new po8(this));
        oo8Var.setVisibility(4);
        if (z2) {
            addView(oo8Var, eff.e(-1, -1, 51));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.j0 = frameLayout2;
        addView(frameLayout2, eff.e(-1, (!z2 ? 40 : 0) + 186, 83));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setBackgroundColor(-16777216);
        frameLayout2.addView(frameLayout3, eff.e(-1, 48, 83));
        TextView textView = new TextView(context);
        this.l0 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackgroundDrawable(d7c.d0(-12763843, 0, -1));
        textView.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
        textView.setText(uo6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(cn.o());
        frameLayout3.addView(textView, eff.e(-2, -1, 51));
        TextView textView2 = new TextView(context);
        this.k0 = textView2;
        textView2.setTextSize(1, 14.0f);
        int i6 = d7c.ig;
        f8c.X(textView2, i6, z6cVar);
        textView2.setGravity(17);
        textView2.setBackgroundDrawable(d7c.d0(-12763843, 0, -1));
        textView2.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
        textView2.setText(uo6.M0(2131751277, null).toUpperCase());
        textView2.setTypeface(cn.o());
        frameLayout3.addView(textView2, eff.e(-2, -1, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout3.addView(linearLayout, eff.e(-2, -1, 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232298);
        f8c.s(imageView, i6, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setBackgroundDrawable(d7c.d0(1090519039, 1, -1));
        linearLayout.addView(imageView, eff.o(56, 48));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                z6c z6cVar2 = z6cVar;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        xo8Var.C0 = (byte) 0;
                        f8c.s(xo8Var.D0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.E0.setColorFilter((ColorFilter) null);
                        xo8Var.F0.setColorFilter((ColorFilter) null);
                        xo8Var.c();
                        return;
                    case 1:
                        xo8Var.C0 = (byte) 1;
                        xo8Var.D0.setColorFilter((ColorFilter) null);
                        f8c.s(xo8Var.E0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.F0.setColorFilter((ColorFilter) null);
                        xo8Var.c();
                        return;
                    default:
                        xo8Var.C0 = (byte) 2;
                        xo8Var.D0.setColorFilter((ColorFilter) null);
                        xo8Var.E0.setColorFilter((ColorFilter) null);
                        f8c.s(xo8Var.F0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.c();
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.E0 = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232293);
        imageView2.setBackgroundDrawable(d7c.d0(1090519039, 1, -1));
        linearLayout.addView(imageView2, eff.o(56, 48));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                z6c z6cVar2 = z6cVar;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        xo8Var.C0 = (byte) 0;
                        f8c.s(xo8Var.D0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.E0.setColorFilter((ColorFilter) null);
                        xo8Var.F0.setColorFilter((ColorFilter) null);
                        xo8Var.c();
                        return;
                    case 1:
                        xo8Var.C0 = (byte) 1;
                        xo8Var.D0.setColorFilter((ColorFilter) null);
                        f8c.s(xo8Var.E0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.F0.setColorFilter((ColorFilter) null);
                        xo8Var.c();
                        return;
                    default:
                        xo8Var.C0 = (byte) 2;
                        xo8Var.D0.setColorFilter((ColorFilter) null);
                        xo8Var.E0.setColorFilter((ColorFilter) null);
                        f8c.s(xo8Var.F0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.c();
                        return;
                }
            }
        });
        if (xycVar != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = new ImageView(context);
        this.F0 = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232295);
        imageView3.setBackgroundDrawable(d7c.d0(1090519039, 1, -1));
        linearLayout.addView(imageView3, eff.o(56, 48));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                z6c z6cVar2 = z6cVar;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        xo8Var.C0 = (byte) 0;
                        f8c.s(xo8Var.D0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.E0.setColorFilter((ColorFilter) null);
                        xo8Var.F0.setColorFilter((ColorFilter) null);
                        xo8Var.c();
                        return;
                    case 1:
                        xo8Var.C0 = (byte) 1;
                        xo8Var.D0.setColorFilter((ColorFilter) null);
                        f8c.s(xo8Var.E0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.F0.setColorFilter((ColorFilter) null);
                        xo8Var.c();
                        return;
                    default:
                        xo8Var.C0 = (byte) 2;
                        xo8Var.D0.setColorFilter((ColorFilter) null);
                        xo8Var.E0.setColorFilter((ColorFilter) null);
                        f8c.s(xo8Var.F0, d7c.ig, z6cVar2, PorterDuff.Mode.MULTIPLY);
                        xo8Var.c();
                        return;
                }
            }
        });
        wo8 wo8Var = new wo8(context);
        this.q0 = wo8Var;
        bi6 bi6Var = new bi6();
        bi6Var.i1(1);
        wo8Var.setLayoutManager(bi6Var);
        wo8Var.setClipToPadding(false);
        wo8Var.setOverScrollMode(2);
        wo8Var.setAdapter(new ra2(this, context, (byte) 10));
        frameLayout2.addView(wo8Var, eff.e(-1, (!z2 ? 60 : 0) + 120, 51));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.x0 = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout2.addView(frameLayout4, eff.d(-1, 78.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        frameLayout4.addView(linearLayout2, eff.e(-2, -2, 1));
        int i7 = 0;
        while (i7 < 4) {
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setTag(Integer.valueOf(i7));
            this.y0[i7] = new RadioButton(context);
            this.y0[i7].setSize(cn.M(20.0f));
            frameLayout5.addView(this.y0[i7], eff.e(30, 30, 49));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 12.0f);
            textView3.setGravity(16);
            if (i7 == 0) {
                String M0 = uo6.M0(2131751615, null);
                textView3.setText(M0.substring(0, 1).toUpperCase() + M0.substring(1).toLowerCase());
                textView3.setTextColor(-1);
                this.y0[i7].b(-1, -1);
            } else if (i7 == 1) {
                String M02 = uo6.M0(2131751612, null);
                textView3.setText(M02.substring(0, 1).toUpperCase() + M02.substring(1).toLowerCase());
                textView3.setTextColor(-1684147);
                this.y0[i7].b(-1684147, -1684147);
            } else if (i7 == 2) {
                String M03 = uo6.M0(2131751613, null);
                textView3.setText(M03.substring(0, 1).toUpperCase() + M03.substring(1).toLowerCase());
                textView3.setTextColor(-10831009);
                this.y0[i7].b(-10831009, -10831009);
            } else if (i7 == 3) {
                String M04 = uo6.M0(2131751614, null);
                textView3.setText(M04.substring(0, 1).toUpperCase() + M04.substring(1).toLowerCase());
                textView3.setTextColor(-12734994);
                this.y0[i7].b(-12734994, -12734994);
            }
            frameLayout5.addView(textView3, eff.d(-2, -2.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
            linearLayout2.addView(frameLayout5, eff.k(i7 == 0 ? 0.0f : 30.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            frameLayout5.setOnClickListener(new View.OnClickListener(this) {
                public final xo8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    byte b = r2;
                    xo8 xo8Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) view.getTag()).intValue();
                            xo8Var.d0.a = intValue;
                            for (int i8 = 0; i8 < 4; i8++) {
                                RadioButton radioButton = xo8Var.y0[i8];
                                if (i8 == intValue) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                radioButton.a(z4, true);
                            }
                            xo8Var.t0.invalidate();
                            return;
                        case 1:
                            xo8Var.a0 = 0;
                            xo8Var.e();
                            xo8Var.s0.setVisibility(4);
                            io4 io4Var = xo8Var.p0;
                            if (io4Var != null) {
                                io4Var.b(false, false, false);
                                return;
                            }
                            return;
                        case 2:
                            xo8Var.a0 = 1;
                            xo8Var.e();
                            mo8 mo8Var = xo8Var.s0;
                            mo8Var.setVisibility(0);
                            mo8Var.setType(1);
                            io4 io4Var2 = xo8Var.p0;
                            if (io4Var2 != null) {
                                io4Var2.b(false, false, false);
                                return;
                            }
                            return;
                        default:
                            xo8Var.a0 = 2;
                            xo8Var.e();
                            mo8 mo8Var2 = xo8Var.s0;
                            mo8Var2.setVisibility(0);
                            mo8Var2.setType(0);
                            io4 io4Var3 = xo8Var.p0;
                            if (io4Var3 != null) {
                                io4Var3.b(false, false, false);
                                return;
                            }
                            return;
                    }
                }
            });
            i7++;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r0 = frameLayout6;
        frameLayout6.setVisibility(4);
        this.j0.addView(frameLayout6, eff.d(280, 60.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.u0 = textView4;
        textView4.setCompoundDrawablePadding(cn.M(2.0f));
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(1);
        textView4.setText(uo6.M0(2131753628, null));
        frameLayout6.addView(textView4, eff.c(60.0f, 80));
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        xo8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = xo8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        xo8Var.t0.invalidate();
                        return;
                    case 1:
                        xo8Var.a0 = 0;
                        xo8Var.e();
                        xo8Var.s0.setVisibility(4);
                        io4 io4Var = xo8Var.p0;
                        if (io4Var != null) {
                            io4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        xo8Var.a0 = 1;
                        xo8Var.e();
                        mo8 mo8Var = xo8Var.s0;
                        mo8Var.setVisibility(0);
                        mo8Var.setType(1);
                        io4 io4Var2 = xo8Var.p0;
                        if (io4Var2 != null) {
                            io4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        xo8Var.a0 = 2;
                        xo8Var.e();
                        mo8 mo8Var2 = xo8Var.s0;
                        mo8Var2.setVisibility(0);
                        mo8Var2.setType(0);
                        io4 io4Var3 = xo8Var.p0;
                        if (io4Var3 != null) {
                            io4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView5 = new TextView(context);
        this.v0 = textView5;
        textView5.setCompoundDrawablePadding(cn.M(2.0f));
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(1);
        textView5.setText(uo6.M0(2131753627, null));
        frameLayout6.addView(textView5, eff.d(80, 80.0f, 51, 100.0f, 0.0f, 0.0f, 0.0f));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        xo8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = xo8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        xo8Var.t0.invalidate();
                        return;
                    case 1:
                        xo8Var.a0 = 0;
                        xo8Var.e();
                        xo8Var.s0.setVisibility(4);
                        io4 io4Var = xo8Var.p0;
                        if (io4Var != null) {
                            io4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        xo8Var.a0 = 1;
                        xo8Var.e();
                        mo8 mo8Var = xo8Var.s0;
                        mo8Var.setVisibility(0);
                        mo8Var.setType(1);
                        io4 io4Var2 = xo8Var.p0;
                        if (io4Var2 != null) {
                            io4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        xo8Var.a0 = 2;
                        xo8Var.e();
                        mo8 mo8Var2 = xo8Var.s0;
                        mo8Var2.setVisibility(0);
                        mo8Var2.setType(0);
                        io4 io4Var3 = xo8Var.p0;
                        if (io4Var3 != null) {
                            io4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView6 = new TextView(context);
        this.w0 = textView6;
        textView6.setCompoundDrawablePadding(cn.M(2.0f));
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(1);
        textView6.setText(uo6.M0(2131753629, null));
        frameLayout6.addView(textView6, eff.d(80, 80.0f, 51, 200.0f, 0.0f, 0.0f, 0.0f));
        textView6.setOnClickListener(new View.OnClickListener(this) {
            public final xo8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                xo8 xo8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        xo8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = xo8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        xo8Var.t0.invalidate();
                        return;
                    case 1:
                        xo8Var.a0 = 0;
                        xo8Var.e();
                        xo8Var.s0.setVisibility(4);
                        io4 io4Var = xo8Var.p0;
                        if (io4Var != null) {
                            io4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        xo8Var.a0 = 1;
                        xo8Var.e();
                        mo8 mo8Var = xo8Var.s0;
                        mo8Var.setVisibility(0);
                        mo8Var.setType(1);
                        io4 io4Var2 = xo8Var.p0;
                        if (io4Var2 != null) {
                            io4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        xo8Var.a0 = 2;
                        xo8Var.e();
                        mo8 mo8Var2 = xo8Var.s0;
                        mo8Var2.setVisibility(0);
                        mo8Var2.setType(0);
                        io4 io4Var3 = xo8Var.p0;
                        if (io4Var3 != null) {
                            io4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        e();
        if (this.B0 || !z2) {
            return;
        }
        if (this.n0) {
            ((FrameLayout.LayoutParams) this.m0.getLayoutParams()).topMargin = cn.m;
        }
        ((FrameLayout.LayoutParams) this.t0.getLayoutParams()).topMargin = cn.m;
    }

    private void setShowOriginal(boolean z) {
        if (this.a != z) {
            this.a = z;
            io4 io4Var = this.p0;
            if (io4Var != null) {
                io4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final boolean A0() {
        return !this.d0.r();
    }

    @Override
    public final ByteBuffer T() {
        w35 w35Var = this.d0;
        w35Var.c();
        return (ByteBuffer) w35Var.f;
    }

    public final boolean a() {
        n17 n17Var = this.i0;
        float f = this.K;
        w35 w35Var = this.d0;
        if (n17Var != null) {
            if (f == n17Var.a && this.M == n17Var.d && this.T == n17Var.j && this.L == n17Var.c && this.N == n17Var.e && this.O == n17Var.f && this.V == n17Var.l && this.U == n17Var.k && this.W == n17Var.m && this.b0 == n17Var.o && this.P == n17Var.g && this.Q == n17Var.b && this.S == n17Var.i && this.R == n17Var.h && w35Var.r()) {
                return false;
            }
            return true;
        } else if (f == 0.0f && this.M == 0.0f && this.T == 0.0f && this.L == 0.0f && this.N == 0.0f && this.O == 0.0f && this.V == 0.0f && this.U == 0.0f && this.W == 0.0f && this.b0 == 0.0f && this.P == 0.0f && this.Q == 0.0f && this.S == 0 && this.R == 0 && w35Var.r()) {
            return false;
        } else {
            return true;
        }
    }

    public final void b() {
        boolean z = this.n0;
        TextureView textureView = this.m0;
        if (z) {
            io4 io4Var = this.p0;
            if (io4Var != null) {
                io4Var.postRunnable(new go4(io4Var, (byte) 0));
                this.p0 = null;
            }
            textureView.setVisibility(8);
        } else if (textureView instanceof xyc) {
            xyc xycVar = (xyc) textureView;
            n17 n17Var = this.i0;
            if (n17Var == null) {
                xycVar.setDelegate(null);
                return;
            }
            io4 io4Var2 = this.p0;
            if (io4Var2 != null) {
                io4Var2.c(new jo4(n17Var, (byte) 0));
            }
        }
    }

    public final void c() {
        boolean z;
        byte b = this.C0;
        wo8 wo8Var = this.q0;
        oo8 oo8Var = this.t0;
        FrameLayout frameLayout = this.x0;
        FrameLayout frameLayout2 = this.r0;
        mo8 mo8Var = this.s0;
        if (b == 0) {
            mo8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            frameLayout.setVisibility(4);
            oo8Var.setVisibility(4);
            wo8Var.setVisibility(0);
        } else if (b == 1) {
            wo8Var.setVisibility(4);
            frameLayout.setVisibility(4);
            oo8Var.setVisibility(4);
            frameLayout2.setVisibility(0);
            if (this.a0 != 0) {
                mo8Var.setVisibility(0);
            }
            e();
        } else if (b == 2) {
            wo8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            mo8Var.setVisibility(4);
            frameLayout.setVisibility(0);
            oo8Var.setVisibility(0);
            this.d0.a = 0;
            for (int i = 0; i < 4; i++) {
                RadioButton radioButton = this.y0[i];
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                radioButton.a(z, false);
            }
        }
    }

    public final void d() {
        boolean z;
        if (Math.abs(this.K) < 0.1f && Math.abs(this.Q) < 0.1f && Math.abs(this.L) < 0.1f && Math.abs(this.M) < 0.1f && Math.abs(this.N) < 0.1f && Math.abs(this.O) < 0.1f && Math.abs(this.P) < 0.1f && this.R == 0 && this.S == 0 && Math.abs(this.T) < 0.1f && Math.abs(this.U) < 0.1f && Math.abs(this.V) < 0.1f && Math.abs(this.W) < 0.1f && this.a0 == 0 && Math.abs(this.b0) < 0.1f && this.d0.r()) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TextureView textureView;
        boolean drawChild = super.drawChild(canvas, view, j);
        kd8 kd8Var = this.z0;
        if (kd8Var != null && view == (textureView = this.m0)) {
            canvas.save();
            canvas.translate(textureView.getLeft(), textureView.getTop());
            Bitmap bitmap = this.H0;
            if (bitmap != null && textureView.getVisibility() == 0) {
                int measuredWidth = textureView.getMeasuredWidth();
                int measuredHeight = textureView.getMeasuredHeight();
                Rect rect = this.I0;
                rect.set(0, 0, measuredWidth, measuredHeight);
                Paint paint = this.K0;
                int i = this.L0;
                if (i != 0) {
                    Matrix matrix = this.J0;
                    matrix.reset();
                    matrix.postRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    float height = (bitmap.getHeight() - bitmap.getWidth()) / 2.0f;
                    matrix.postTranslate(height, -height);
                    matrix.postScale(rect.width() / bitmap.getHeight(), rect.height() / bitmap.getWidth());
                    canvas.drawBitmap(bitmap, matrix, paint);
                } else {
                    canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                }
            }
            float measuredWidth2 = textureView.getMeasuredWidth() / kd8Var.getMeasuredWidth();
            canvas.scale(measuredWidth2, measuredWidth2);
            kd8Var.draw(canvas);
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        int i = this.a0;
        TextView textView = this.w0;
        TextView textView2 = this.v0;
        z6c z6cVar = this.M0;
        TextView textView3 = this.u0;
        if (i == 0) {
            Drawable mutate = textView3.getContext().getResources().getDrawable(2131232085).mutate();
            int i2 = d7c.ig;
            f8c.x(this, mutate, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
            textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
            textView3.setTextColor(d7c.u0(i2, z6cVar));
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232086, 0, 0);
            textView2.setTextColor(-1);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 1) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView3.setTextColor(-1);
            Drawable mutate2 = textView3.getContext().getResources().getDrawable(2131232086).mutate();
            int i3 = d7c.ig;
            f8c.x(this, mutate2, i3, z6cVar, PorterDuff.Mode.MULTIPLY);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate2, (Drawable) null, (Drawable) null);
            textView2.setTextColor(d7c.u0(i3, z6cVar));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 2) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView3.setTextColor(-1);
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232086, 0, 0);
            textView2.setTextColor(-1);
            Drawable mutate3 = textView3.getContext().getResources().getDrawable(2131232084).mutate();
            int i4 = d7c.ig;
            f8c.x(this, mutate3, i4, z6cVar, PorterDuff.Mode.MULTIPLY);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate3, (Drawable) null, (Drawable) null);
            textView.setTextColor(d7c.u0(i4, z6cVar));
        }
        d();
    }

    public Bitmap getBitmap() {
        io4 io4Var = this.p0;
        if (io4Var != null && io4Var.f && io4Var.isAlive()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                if (io4Var.postRunnable(new on4(io4Var, bitmapArr, countDownLatch, (byte) 2))) {
                    countDownLatch.await();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    @Override
    public float getBlurAngle() {
        return this.h0;
    }

    public mo8 getBlurControl() {
        return this.s0;
    }

    @Override
    public float getBlurExcludeBlurSize() {
        return this.g0;
    }

    @Override
    public PointF getBlurExcludePoint() {
        return this.f0;
    }

    @Override
    public float getBlurExcludeSize() {
        return this.e0;
    }

    @Override
    public int getBlurType() {
        return this.a0;
    }

    public TextView getCancelTextView() {
        return this.l0;
    }

    @Override
    public float getContrastValue() {
        return y50.B(this.M, 100.0f, 0.3f, 1.0f);
    }

    public oo8 getCurveControl() {
        return this.t0;
    }

    public TextView getDoneTextView() {
        return this.k0;
    }

    @Override
    public float getEnhanceValue() {
        return this.K / 100.0f;
    }

    @Override
    public float getExposureValue() {
        return this.L / 100.0f;
    }

    @Override
    public float getFadeValue() {
        return this.P / 100.0f;
    }

    @Override
    public float getGrainValue() {
        return (this.W / 100.0f) * 0.04f;
    }

    @Override
    public float getHighlightsValue() {
        return y50.A(this.T, 0.75f, 100.0f, 100.0f);
    }

    public TextureView getMyTextureView() {
        if (this.n0 && !this.o0) {
            return this.m0;
        }
        return null;
    }

    @Override
    public float getSaturationValue() {
        float f = this.O / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    public n17 getSavedFilterState() {
        n17 n17Var = new n17();
        n17Var.a = this.K;
        n17Var.c = this.L;
        n17Var.d = this.M;
        n17Var.e = this.N;
        n17Var.f = this.O;
        n17Var.g = this.P;
        n17Var.b = this.Q;
        n17Var.h = this.R;
        n17Var.i = this.S;
        n17Var.j = this.T;
        n17Var.k = this.U;
        n17Var.l = this.V;
        n17Var.m = this.W;
        n17Var.n = this.a0;
        n17Var.o = this.b0;
        n17Var.p = this.d0;
        n17Var.q = this.e0;
        n17Var.r = this.f0;
        n17Var.s = this.g0;
        n17Var.t = this.h0;
        this.i0 = n17Var;
        return n17Var;
    }

    @Override
    public float getShadowsValue() {
        return y50.A(this.U, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public float getSharpenValue() {
        return y50.B(this.b0, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public float getSoftenSkinValue() {
        return this.Q / 100.0f;
    }

    @Override
    public int getTintHighlightsColor() {
        return this.S;
    }

    @Override
    public float getTintHighlightsIntensityValue() {
        if (this.S == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public int getTintShadowsColor() {
        return this.R;
    }

    @Override
    public float getTintShadowsIntensityValue() {
        if (this.R == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    public FrameLayout getToolsView() {
        return this.j0;
    }

    public Bitmap getUiBlurBitmap() {
        xo0 xo0Var;
        io4 io4Var = this.p0;
        if (io4Var == null || (xo0Var = io4Var.M) == null) {
            return null;
        }
        synchronized (xo0Var.n) {
            if (!xo0Var.q) {
                return null;
            }
            return xo0Var.p;
        }
    }

    @Override
    public float getVignetteValue() {
        return this.V / 100.0f;
    }

    @Override
    public float getWarmthValue() {
        return this.N / 100.0f;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                setShowOriginal(false);
            }
        } else {
            TextureView textureView = this.m0;
            if (textureView instanceof xyc) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                sm9 sm9Var = ((xyc) textureView).c;
                float f = sm9Var.a;
                if (x >= f && x <= f + sm9Var.c) {
                    float f2 = sm9Var.b;
                    if (y >= f2 && y <= f2 + sm9Var.d) {
                        setShowOriginal(true);
                    }
                }
            } else if (motionEvent.getX() >= textureView.getX() && motionEvent.getY() >= textureView.getY() && motionEvent.getX() <= textureView.getX() + textureView.getWidth() && motionEvent.getY() <= textureView.getY() + textureView.getHeight()) {
                setShowOriginal(true);
            }
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float width;
        int height;
        float f;
        float f2;
        float f3;
        float ceil;
        float f4;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.o0) {
            int M = size - cn.M(28.0f);
            int M2 = cn.M(214.0f);
            boolean z = this.B0;
            if (!z) {
                i3 = cn.m;
            } else {
                i3 = 0;
            }
            int i6 = size2 - (M2 + i3);
            TextureView textureView = this.m0;
            Bitmap bitmap = this.G0;
            if (bitmap != null) {
                int i7 = this.L0 % 360;
                if (i7 != 90 && i7 != 270) {
                    width = bitmap.getWidth();
                    height = bitmap.getHeight();
                } else {
                    width = bitmap.getHeight();
                    height = bitmap.getWidth();
                }
            } else {
                width = textureView.getWidth();
                height = textureView.getHeight();
            }
            float f5 = M;
            float f6 = i6;
            if (f5 / width > f6 / height) {
                f4 = (int) Math.ceil(width * f3);
                ceil = f6;
            } else {
                ceil = (int) Math.ceil(f * f2);
                f4 = f5;
            }
            int ceil2 = (int) Math.ceil(((f5 - f4) / 2.0f) + cn.M(14.0f));
            float M3 = ((f6 - ceil) / 2.0f) + cn.M(14.0f);
            if (!z) {
                i4 = cn.m;
            } else {
                i4 = 0;
            }
            int ceil3 = (int) Math.ceil(M3 + i4);
            int i8 = (int) f4;
            int i9 = (int) ceil;
            if (this.n0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textureView.getLayoutParams();
                layoutParams.leftMargin = ceil2;
                layoutParams.topMargin = ceil3;
                layoutParams.width = i8;
                layoutParams.height = i9;
            }
            float f7 = ceil2;
            if (!z) {
                i5 = cn.m;
            } else {
                i5 = 0;
            }
            float f8 = ceil3 - i5;
            float f9 = i8;
            float f10 = i9;
            oo8 oo8Var = this.t0;
            sm9 sm9Var = oo8Var.e;
            sm9Var.a = f7;
            sm9Var.b = f8;
            sm9Var.c = f9;
            sm9Var.d = f10;
            mo8 mo8Var = this.s0;
            d5b d5bVar = mo8Var.d;
            d5bVar.a = f9;
            d5bVar.b = f10;
            ((FrameLayout.LayoutParams) mo8Var.getLayoutParams()).height = cn.M(38.0f) + i6;
            ((FrameLayout.LayoutParams) oo8Var.getLayoutParams()).height = cn.M(28.0f) + i6;
            if (cn.S1()) {
                int M4 = cn.M(86.0f) * 10;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.q0.getLayoutParams();
                if (M4 < M) {
                    layoutParams2.width = M4;
                    layoutParams2.leftMargin = (M - M4) / 2;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.leftMargin = 0;
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void setEnhanceValue(float f) {
        this.K = f * 100.0f;
        d();
        int i = 0;
        while (true) {
            wo8 wo8Var = this.q0;
            if (i >= wo8Var.getChildCount()) {
                break;
            }
            View childAt = wo8Var.getChildAt(i);
            if ((childAt instanceof ho8) && RecyclerView.U(childAt) == this.b) {
                ((ho8) childAt).a(uo6.M0(2131751049, null), 0, this.K);
                break;
            }
            i++;
        }
        io4 io4Var = this.p0;
        if (io4Var != null) {
            io4Var.b(true, false, false);
        }
    }

    @Override
    public final boolean x0() {
        if (!this.a && !this.c0) {
            return false;
        }
        return true;
    }
}
