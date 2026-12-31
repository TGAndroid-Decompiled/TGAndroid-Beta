package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.q;
public class q extends FrameLayout implements tue {
    public AnimatorSet H;
    public final EditTextBoldCursor[] I;
    public final e7 J;
    public final ImageView K;
    public final TextView L;
    public final t7 M;
    public int N;
    public byte O;
    public byte P;
    public int Q;
    public final float[] R;
    public final float[] S;
    public LinearGradient T;
    public boolean U;
    public boolean V;
    public int W;
    public final qm2 a;
    public int a0;
    public final Paint b;
    public float b0;
    public final Paint c;
    public long c0;
    public final Paint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final Drawable f;
    public float f0;
    public float g0;
    public boolean h;
    public wue h0;
    public int i0;
    public final RectF n;
    public boolean r;
    public Bitmap s;
    public final ColorPicker$RadioButton[] w;
    public final FrameLayout x;
    public final ah2 y;

    public q(Context context, boolean z, qm2 qm2Var) {
        super(context);
        boolean z2;
        this.n = new RectF();
        this.w = new ColorPicker$RadioButton[4];
        this.O = (byte) 1;
        this.P = (byte) 1;
        this.R = new float[]{0.0f, 0.0f, 1.0f};
        this.S = new float[3];
        this.b0 = 1.0f;
        this.d0 = 0.0f;
        this.e0 = 1.0f;
        this.f0 = 0.0f;
        this.g0 = 1.0f;
        this.a = qm2Var;
        this.I = new EditTextBoldCursor[2];
        setWillNotDraw(false);
        this.f = context.getResources().getDrawable(2131231609).mutate();
        this.d = new Paint(1);
        this.b = new Paint(5);
        this.c = new Paint(5);
        Paint paint = new Paint();
        this.e = paint;
        paint.setColor(301989888);
        setClipChildren(false);
        ah2 ah2Var = new ah2(this, context);
        this.y = ah2Var;
        ah2Var.setOrientation(0);
        addView(ah2Var, g2i.d(-1, 54.0f, 51, 27.0f, -6.0f, 17.0f, 0.0f));
        ah2Var.setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClipChildren(false);
        addView(frameLayout, g2i.d(174, 30.0f, 49, 72.0f, 1.0f, 0.0f, 0.0f));
        for (int i = 0; i < 4; i++) {
            this.w[i] = new ColorPicker$RadioButton(context);
            ColorPicker$RadioButton colorPicker$RadioButton = this.w[i];
            if (this.W == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            colorPicker$RadioButton.d = z2;
            colorPicker$RadioButton.b(false);
            this.x.addView(this.w[i], g2i.d(30, 30.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.w[i].setOnClickListener(new View.OnClickListener(this) {
                public final q b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    q qVar = this.b;
                    switch (b) {
                        case 0:
                            qVar.d(view);
                            return;
                        default:
                            qVar.M.V(null, null);
                            return;
                    }
                }
            });
        }
        int i2 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.I;
            if (i2 >= editTextBoldCursorArr.length) {
                break;
            }
            if (i2 % 2 == 0) {
                editTextBoldCursorArr[i2] = new nm2(this, context, i2, (byte) 0);
                this.I[i2].setBackgroundDrawable(null);
                this.I[i2].setText("#");
                this.I[i2].setEnabled(false);
                this.I[i2].setFocusable(false);
                this.I[i2].setPadding(0, pm.M(5.0f), 0, pm.M(16.0f));
                this.y.addView(this.I[i2], g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -1));
            } else {
                editTextBoldCursorArr[i2] = new nm2(this, context, i2, (byte) 1);
                this.I[i2].setBackgroundDrawable(null);
                this.I[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
                this.I[i2].setHint("8BC6ED");
                this.I[i2].setPadding(0, pm.M(5.0f), 0, pm.M(16.0f));
                this.y.addView(this.I[i2], g2i.k(0.0f, 0.0f, 0.0f, 0.0f, 71, -1));
                this.I[i2].addTextChangedListener(new p(this, i2));
                this.I[i2].setOnEditorActionListener(new aj((byte) 1));
            }
            this.I[i2].setTextSize(1, 16.0f);
            bwe.D(this.I[i2], ave.B6, this.h0);
            EditTextBoldCursor editTextBoldCursor = this.I[i2];
            int i3 = ave.A6;
            bwe.X(editTextBoldCursor, i3, this.h0);
            this.I[i2].setCursorColor(ave.u0(i3, this.h0));
            this.I[i2].setCursorSize(pm.M(18.0f));
            this.I[i2].setCursorWidth(1.5f);
            this.I[i2].setSingleLine(true);
            this.I[i2].setGravity(19);
            this.I[i2].setHeaderHintColor(ave.u0(ave.F6, this.h0));
            this.I[i2].setTransformHintToHeader(true);
            this.I[i2].setInputType(524416);
            this.I[i2].setImeOptions(268435462);
            if (i2 == 1) {
                this.I[i2].requestFocus();
            } else if (i2 == 2 || i2 == 3) {
                this.I[i2].setVisibility(8);
            }
            i2++;
        }
        ImageView imageView = new ImageView(getContext());
        this.K = imageView;
        int i4 = ave.C5;
        rq9 d0 = ave.d0(ave.u0(i4, this.h0), 1, -1);
        xve M = bwe.M(i4);
        wue wueVar = this.h0;
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar);
        imageView.setImageResource(2131232057);
        int i5 = ave.A6;
        wue wueVar2 = this.h0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i5, wueVar2, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final q b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z3;
                boolean z4;
                byte b = r2;
                q qVar = this.b;
                switch (b) {
                    case 0:
                        Property property = View.TRANSLATION_X;
                        Property property2 = View.SCALE_Y;
                        Property property3 = View.SCALE_X;
                        Property property4 = View.ALPHA;
                        qm2 qm2Var2 = qVar.a;
                        e7 e7Var = qVar.J;
                        ImageView imageView2 = qVar.K;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr = qVar.w;
                        if (qVar.H == null) {
                            byte b2 = qVar.O;
                            if (b2 == 1) {
                                ColorPicker$RadioButton colorPicker$RadioButton2 = colorPicker$RadioButtonArr[1];
                                if (colorPicker$RadioButton2.e == 0) {
                                    colorPicker$RadioButton2.a(q.c(colorPicker$RadioButtonArr[0].e));
                                }
                                if (qVar.h) {
                                    qm2Var2.v(colorPicker$RadioButtonArr[0].e, 0, true);
                                }
                                qm2Var2.v(colorPicker$RadioButtonArr[1].e, 1, true);
                                qVar.O = (byte) 2;
                            } else if (b2 == 2) {
                                qVar.O = (byte) 3;
                                if (colorPicker$RadioButtonArr[2].e == 0) {
                                    float[] fArr = new float[3];
                                    Color.colorToHSV(colorPicker$RadioButtonArr[0].e, fArr);
                                    float f = fArr[0];
                                    if (f > 180.0f) {
                                        fArr[0] = f - 60.0f;
                                    } else {
                                        fArr[0] = f + 60.0f;
                                    }
                                    colorPicker$RadioButtonArr[2].a(Color.HSVToColor(255, fArr));
                                }
                                qm2Var2.v(colorPicker$RadioButtonArr[2].e, 2, true);
                            } else if (b2 == 3) {
                                qVar.O = (byte) 4;
                                ColorPicker$RadioButton colorPicker$RadioButton3 = colorPicker$RadioButtonArr[3];
                                if (colorPicker$RadioButton3.e == 0) {
                                    colorPicker$RadioButton3.a(q.c(colorPicker$RadioButtonArr[2].e));
                                }
                                qm2Var2.v(colorPicker$RadioButtonArr[3].e, 3, true);
                            } else {
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qVar.O < qVar.P) {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property2, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property, vp1.i(qVar.O, 1, pm.M(13.0f), (qVar.O - 1) * pm.M(30.0f))));
                            } else {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property, vp1.i(qVar.O, 1, pm.M(13.0f), (qVar.O - 1) * pm.M(30.0f))));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property4, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property2, 0.0f));
                            }
                            if (qVar.O > 1) {
                                if (e7Var.getVisibility() != 0) {
                                    e7Var.setScaleX(0.0f);
                                    e7Var.setScaleY(0.0f);
                                }
                                e7Var.setVisibility(0);
                                arrayList.add(ObjectAnimator.ofFloat(e7Var, property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var, property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var, property2, 1.0f));
                            }
                            colorPicker$RadioButtonArr[qVar.O - 1].callOnClick();
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList, false);
                            qVar.H.playTogether(arrayList);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(t43.g);
                            qVar.H.addListener(new om2(qVar, (byte) 0));
                            qVar.H.start();
                            return;
                        }
                        return;
                    default:
                        Property property5 = View.TRANSLATION_X;
                        Property property6 = View.SCALE_Y;
                        Property property7 = View.SCALE_X;
                        Property property8 = View.ALPHA;
                        e7 e7Var2 = qVar.J;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr2 = qVar.w;
                        ImageView imageView3 = qVar.K;
                        if (qVar.H == null) {
                            ArrayList arrayList2 = new ArrayList();
                            byte b3 = qVar.O;
                            if (b3 == 2) {
                                qVar.O = (byte) 1;
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var2, property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var2, property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var2, property6, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property5, 0.0f));
                            } else if (b3 == 3) {
                                qVar.O = (byte) 2;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property5, pm.M(13.0f) + pm.M(30.0f)));
                            } else if (b3 == 4) {
                                qVar.O = (byte) 3;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property5, (pm.M(30.0f) << 1) + (pm.M(13.0f) << 1)));
                            } else {
                                return;
                            }
                            if (qVar.O < qVar.P) {
                                imageView3.setVisibility(0);
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property8, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property7, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property6, 1.0f));
                            } else {
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property6, 0.0f));
                            }
                            int i6 = qVar.W;
                            if (i6 != 3) {
                                ColorPicker$RadioButton colorPicker$RadioButton4 = colorPicker$RadioButtonArr2[i6];
                                for (int i7 = i6 + 1; i7 < colorPicker$RadioButtonArr2.length; i7++) {
                                    colorPicker$RadioButtonArr2[i7 - 1] = colorPicker$RadioButtonArr2[i7];
                                }
                                colorPicker$RadioButtonArr2[3] = colorPicker$RadioButton4;
                            }
                            int i8 = qVar.a0;
                            if (i8 >= 0 && i8 < qVar.W) {
                                colorPicker$RadioButtonArr2[i8].callOnClick();
                            } else {
                                colorPicker$RadioButtonArr2[qVar.O - 1].callOnClick();
                            }
                            for (int i9 = 0; i9 < colorPicker$RadioButtonArr2.length; i9++) {
                                byte b4 = qVar.O;
                                qm2 qm2Var3 = qVar.a;
                                if (i9 < b4) {
                                    int i10 = colorPicker$RadioButtonArr2[i9].e;
                                    if (i9 == colorPicker$RadioButtonArr2.length - 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    qm2Var3.v(i10, i9, z4);
                                } else {
                                    if (i9 == colorPicker$RadioButtonArr2.length - 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    qm2Var3.v(0, i9, z3);
                                }
                            }
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList2, true);
                            qVar.H.playTogether(arrayList2);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(t43.g);
                            qVar.H.addListener(new om2(qVar, (byte) 1));
                            qVar.H.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(rf6.M0(2131754479, null));
        addView(imageView, g2i.d(30, 30.0f, 49, 36.0f, 1.0f, 0.0f, 0.0f));
        e7 e7Var = new e7((byte) 1, getContext(), this);
        this.J = e7Var;
        rq9 d02 = ave.d0(ave.u0(i4, this.h0), 1, -1);
        xve M2 = bwe.M(i4);
        wue wueVar3 = this.h0;
        e7Var.setBackground(d02);
        bwe.j(e7Var, d02, null, M2, wueVar3);
        e7Var.setImageResource(2131232111);
        bwe.s(e7Var, i5, this.h0, mode);
        e7Var.setAlpha(0.0f);
        e7Var.setScaleX(0.0f);
        e7Var.setScaleY(0.0f);
        e7Var.setScaleType(scaleType);
        e7Var.setVisibility(4);
        e7Var.setOnClickListener(new View.OnClickListener(this) {
            public final q b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z3;
                boolean z4;
                byte b = r2;
                q qVar = this.b;
                switch (b) {
                    case 0:
                        Property property = View.TRANSLATION_X;
                        Property property2 = View.SCALE_Y;
                        Property property3 = View.SCALE_X;
                        Property property4 = View.ALPHA;
                        qm2 qm2Var2 = qVar.a;
                        e7 e7Var2 = qVar.J;
                        ImageView imageView2 = qVar.K;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr = qVar.w;
                        if (qVar.H == null) {
                            byte b2 = qVar.O;
                            if (b2 == 1) {
                                ColorPicker$RadioButton colorPicker$RadioButton2 = colorPicker$RadioButtonArr[1];
                                if (colorPicker$RadioButton2.e == 0) {
                                    colorPicker$RadioButton2.a(q.c(colorPicker$RadioButtonArr[0].e));
                                }
                                if (qVar.h) {
                                    qm2Var2.v(colorPicker$RadioButtonArr[0].e, 0, true);
                                }
                                qm2Var2.v(colorPicker$RadioButtonArr[1].e, 1, true);
                                qVar.O = (byte) 2;
                            } else if (b2 == 2) {
                                qVar.O = (byte) 3;
                                if (colorPicker$RadioButtonArr[2].e == 0) {
                                    float[] fArr = new float[3];
                                    Color.colorToHSV(colorPicker$RadioButtonArr[0].e, fArr);
                                    float f = fArr[0];
                                    if (f > 180.0f) {
                                        fArr[0] = f - 60.0f;
                                    } else {
                                        fArr[0] = f + 60.0f;
                                    }
                                    colorPicker$RadioButtonArr[2].a(Color.HSVToColor(255, fArr));
                                }
                                qm2Var2.v(colorPicker$RadioButtonArr[2].e, 2, true);
                            } else if (b2 == 3) {
                                qVar.O = (byte) 4;
                                ColorPicker$RadioButton colorPicker$RadioButton3 = colorPicker$RadioButtonArr[3];
                                if (colorPicker$RadioButton3.e == 0) {
                                    colorPicker$RadioButton3.a(q.c(colorPicker$RadioButtonArr[2].e));
                                }
                                qm2Var2.v(colorPicker$RadioButtonArr[3].e, 3, true);
                            } else {
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qVar.O < qVar.P) {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property2, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property, vp1.i(qVar.O, 1, pm.M(13.0f), (qVar.O - 1) * pm.M(30.0f))));
                            } else {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property, vp1.i(qVar.O, 1, pm.M(13.0f), (qVar.O - 1) * pm.M(30.0f))));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property4, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, property2, 0.0f));
                            }
                            if (qVar.O > 1) {
                                if (e7Var2.getVisibility() != 0) {
                                    e7Var2.setScaleX(0.0f);
                                    e7Var2.setScaleY(0.0f);
                                }
                                e7Var2.setVisibility(0);
                                arrayList.add(ObjectAnimator.ofFloat(e7Var2, property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var2, property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var2, property2, 1.0f));
                            }
                            colorPicker$RadioButtonArr[qVar.O - 1].callOnClick();
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList, false);
                            qVar.H.playTogether(arrayList);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(t43.g);
                            qVar.H.addListener(new om2(qVar, (byte) 0));
                            qVar.H.start();
                            return;
                        }
                        return;
                    default:
                        Property property5 = View.TRANSLATION_X;
                        Property property6 = View.SCALE_Y;
                        Property property7 = View.SCALE_X;
                        Property property8 = View.ALPHA;
                        e7 e7Var22 = qVar.J;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr2 = qVar.w;
                        ImageView imageView3 = qVar.K;
                        if (qVar.H == null) {
                            ArrayList arrayList2 = new ArrayList();
                            byte b3 = qVar.O;
                            if (b3 == 2) {
                                qVar.O = (byte) 1;
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var22, property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var22, property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var22, property6, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property5, 0.0f));
                            } else if (b3 == 3) {
                                qVar.O = (byte) 2;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property5, pm.M(13.0f) + pm.M(30.0f)));
                            } else if (b3 == 4) {
                                qVar.O = (byte) 3;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property5, (pm.M(30.0f) << 1) + (pm.M(13.0f) << 1)));
                            } else {
                                return;
                            }
                            if (qVar.O < qVar.P) {
                                imageView3.setVisibility(0);
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property8, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property7, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property6, 1.0f));
                            } else {
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, property6, 0.0f));
                            }
                            int i6 = qVar.W;
                            if (i6 != 3) {
                                ColorPicker$RadioButton colorPicker$RadioButton4 = colorPicker$RadioButtonArr2[i6];
                                for (int i7 = i6 + 1; i7 < colorPicker$RadioButtonArr2.length; i7++) {
                                    colorPicker$RadioButtonArr2[i7 - 1] = colorPicker$RadioButtonArr2[i7];
                                }
                                colorPicker$RadioButtonArr2[3] = colorPicker$RadioButton4;
                            }
                            int i8 = qVar.a0;
                            if (i8 >= 0 && i8 < qVar.W) {
                                colorPicker$RadioButtonArr2[i8].callOnClick();
                            } else {
                                colorPicker$RadioButtonArr2[qVar.O - 1].callOnClick();
                            }
                            for (int i9 = 0; i9 < colorPicker$RadioButtonArr2.length; i9++) {
                                byte b4 = qVar.O;
                                qm2 qm2Var3 = qVar.a;
                                if (i9 < b4) {
                                    int i10 = colorPicker$RadioButtonArr2[i9].e;
                                    if (i9 == colorPicker$RadioButtonArr2.length - 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    qm2Var3.v(i10, i9, z4);
                                } else {
                                    if (i9 == colorPicker$RadioButtonArr2.length - 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    qm2Var3.v(0, i9, z3);
                                }
                            }
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList2, true);
                            qVar.H.playTogether(arrayList2);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(t43.g);
                            qVar.H.addListener(new om2(qVar, (byte) 1));
                            qVar.H.start();
                            return;
                        }
                        return;
                }
            }
        });
        e7Var.setContentDescription(rf6.M0(2131752022, null));
        addView(e7Var, g2i.d(30, 30.0f, 51, 97.0f, 1.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.X(textView, i5, this.h0);
        addView(textView, g2i.d(-2, 36.0f, 53, 0.0f, 3.0f, 14.0f, 0.0f));
        textView.setOnClickListener(new u20((byte) 1));
        if (z) {
            t7 t7Var = new t7(context, (t6) null, ave.u0(i5, this.h0));
            this.M = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setIcon(2131231253);
            t7Var.setContentDescription(rf6.M0(2131754834, null));
            t7Var.e(1, 2131232131, rf6.M0(2131747329, null));
            t7Var.e(2, 2131232378, rf6.M0(2131744949, null));
            t7Var.e(3, 2131232123, rf6.M0(2131751409, null));
            t7Var.setMenuYOffset(-pm.M(80.0f));
            t7Var.setSubMenuOpenSide(2);
            t7Var.setDelegate(new mm2(this, (byte) 0));
            t7Var.setAdditionalYOffset(pm.M(72.0f));
            t7Var.setTranslationX(pm.M(6.0f));
            rq9 d03 = ave.d0(ave.u0(i4, this.h0), 1, -1);
            xve M3 = bwe.M(i4);
            wue wueVar4 = this.h0;
            t7Var.setBackground(d03);
            bwe.j(t7Var, d03, null, M3, wueVar4);
            addView(t7Var, g2i.d(30, 30.0f, 53, 0.0f, 2.0f, 10.0f, 0.0f));
            t7Var.setOnClickListener(new View.OnClickListener(this) {
                public final q b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    q qVar = this.b;
                    switch (b) {
                        case 0:
                            qVar.d(view);
                            return;
                        default:
                            qVar.M.V(null, null);
                            return;
                    }
                }
            });
        }
        g(getMeasuredWidth(), null, false);
    }

    public static int c(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float f = fArr[1];
        if (f > 0.5f) {
            fArr[1] = f - 0.15f;
        } else {
            fArr[1] = f + 0.15f;
        }
        float f2 = fArr[0];
        if (f2 > 180.0f) {
            fArr[0] = f2 - 20.0f;
        } else {
            fArr[0] = f2 + 20.0f;
        }
        return Color.HSVToColor(255, fArr);
    }

    private float getBrightness() {
        return Math.max(this.f0, Math.min(this.R[2], this.g0));
    }

    public void setColorInner(int i) {
        Color.colorToHSV(i, this.R);
        int h0 = this.a.h0(this.W);
        if (h0 == 0 || h0 != i) {
            h();
        }
        this.T = null;
        invalidate();
    }

    public final void b(Canvas canvas, int i, int i2, int i3, boolean z) {
        float f;
        float f2;
        float f3;
        if (z) {
            f = 12.0f;
        } else {
            f = 16.0f;
        }
        int M = pm.M(f);
        Drawable drawable = this.f;
        drawable.setBounds(i - M, i2 - M, i + M, M + i2);
        drawable.draw(canvas);
        Paint paint = this.d;
        paint.setColor(-1);
        float f4 = i;
        float f5 = i2;
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 15.0f;
        }
        canvas.drawCircle(f4, f5, pm.M(f2), paint);
        paint.setColor(i3);
        if (z) {
            f3 = 9.0f;
        } else {
            f3 = 13.0f;
        }
        canvas.drawCircle(f4, f5, pm.M(f3), paint);
    }

    public final void d(View view) {
        boolean z;
        ColorPicker$RadioButton colorPicker$RadioButton = (ColorPicker$RadioButton) view;
        int i = 0;
        while (true) {
            ColorPicker$RadioButton[] colorPicker$RadioButtonArr = this.w;
            if (i < colorPicker$RadioButtonArr.length) {
                ColorPicker$RadioButton colorPicker$RadioButton2 = colorPicker$RadioButtonArr[i];
                if (colorPicker$RadioButton2 == colorPicker$RadioButton) {
                    z = true;
                } else {
                    z = false;
                }
                colorPicker$RadioButton2.d = z;
                colorPicker$RadioButton2.b(true);
                if (z) {
                    this.a0 = this.W;
                    this.W = i;
                }
                i++;
            } else {
                int i2 = colorPicker$RadioButton.e;
                setColorInner(i2);
                this.I[1].setText(String.format("%02x%02x%02x", Byte.valueOf((byte) Color.red(i2)), Byte.valueOf((byte) Color.green(i2)), Byte.valueOf((byte) Color.blue(i2))).toUpperCase());
                return;
            }
        }
    }

    public final void e(int i, int i2) {
        if (!this.r) {
            this.r = true;
            if (this.W == i2) {
                String upperCase = String.format("%02x%02x%02x", Byte.valueOf((byte) Color.red(i)), Byte.valueOf((byte) Color.green(i)), Byte.valueOf((byte) Color.blue(i))).toUpperCase();
                EditTextBoldCursor[] editTextBoldCursorArr = this.I;
                editTextBoldCursorArr[1].setText(upperCase);
                editTextBoldCursorArr[1].setSelection(upperCase.length());
            }
            this.w[i2].a(i);
            this.r = false;
        }
        setColorInner(i);
    }

    public final void f(int i, int i2, int i3, boolean z) {
        boolean z2;
        if (i != this.N) {
            this.a0 = 0;
            this.W = 0;
            for (int i4 = 0; i4 < 4; i4++) {
                ColorPicker$RadioButton colorPicker$RadioButton = this.w[i4];
                if (i4 == this.W) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                colorPicker$RadioButton.d = z2;
                colorPicker$RadioButton.b(true);
            }
        }
        this.P = i2;
        this.N = i;
        this.h = z;
        this.O = i3;
        ImageView imageView = this.K;
        if (i3 == 1) {
            imageView.setTranslationX(0.0f);
        } else if (i3 == 2) {
            imageView.setTranslationX(pm.M(13.0f) + pm.M(30.0f));
        } else if (i3 == 3) {
            imageView.setTranslationX((pm.M(30.0f) << 1) + (pm.M(13.0f) << 1));
        } else {
            imageView.setTranslationX(dd8.x(13.0f, 3, pm.M(30.0f) * 3));
        }
        e7 e7Var = this.J;
        t7 t7Var = this.M;
        if (t7Var != null) {
            if (i == 1) {
                t7Var.setVisibility(0);
            } else {
                t7Var.setVisibility(8);
                e7Var.setTranslationX(0.0f);
            }
        }
        if (i2 <= 1) {
            imageView.setVisibility(8);
            e7Var.setVisibility(8);
        } else {
            if (i3 < i2) {
                imageView.setVisibility(0);
                imageView.setScaleX(1.0f);
                imageView.setScaleY(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                imageView.setVisibility(8);
            }
            if (i3 > 1) {
                e7Var.setVisibility(0);
                e7Var.setScaleX(1.0f);
                e7Var.setScaleY(1.0f);
                e7Var.setAlpha(1.0f);
            } else {
                e7Var.setVisibility(8);
            }
        }
        this.y.invalidate();
        g(getMeasuredWidth(), null, false);
    }

    public final void g(int i, ArrayList arrayList, boolean z) {
        float f;
        float f2;
        boolean z2;
        byte b = this.O;
        float f3 = 30.0f;
        int x = dd8.x(13.0f, b - 1, pm.M(30.0f) * b);
        FrameLayout frameLayout = this.x;
        int left = frameLayout.getLeft() + x;
        if (this.N == 1) {
            f = 50.0f;
        } else {
            f = 0.0f;
        }
        int M = i - pm.M(f);
        if (left > M) {
            f2 = left - M;
        } else {
            f2 = 0.0f;
        }
        Property property = View.TRANSLATION_X;
        float f4 = -f2;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, property, f4));
        } else {
            frameLayout.setTranslationX(f4);
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ColorPicker$RadioButton[] colorPicker$RadioButtonArr = this.w;
            if (i2 < colorPicker$RadioButtonArr.length) {
                if (colorPicker$RadioButtonArr[i2].getTag(2131296463) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                byte b2 = this.O;
                Property property2 = View.SCALE_Y;
                Property property3 = View.SCALE_X;
                float f5 = f3;
                Property property4 = View.ALPHA;
                if (i2 < b2) {
                    colorPicker$RadioButtonArr[i2].setVisibility(0);
                    if (arrayList != null) {
                        if (!z2) {
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property4, 1.0f));
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property3, 1.0f));
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property2, 1.0f));
                        }
                        if (!z && (z || i2 == this.O - 1)) {
                            colorPicker$RadioButtonArr[i2].setTranslationX(i3);
                        } else {
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property, i3));
                        }
                    } else {
                        colorPicker$RadioButtonArr[i2].setVisibility(0);
                        if (this.H == null) {
                            colorPicker$RadioButtonArr[i2].setAlpha(1.0f);
                            colorPicker$RadioButtonArr[i2].setScaleX(1.0f);
                            colorPicker$RadioButtonArr[i2].setScaleY(1.0f);
                        }
                        colorPicker$RadioButtonArr[i2].setTranslationX(i3);
                    }
                    colorPicker$RadioButtonArr[i2].setTag(2131296463, 1);
                } else {
                    if (arrayList != null) {
                        if (z2) {
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property4, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property3, 0.0f));
                            arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], property2, 0.0f));
                        }
                    } else {
                        colorPicker$RadioButtonArr[i2].setVisibility(4);
                        if (this.H == null) {
                            colorPicker$RadioButtonArr[i2].setAlpha(0.0f);
                            colorPicker$RadioButtonArr[i2].setScaleX(0.0f);
                            colorPicker$RadioButtonArr[i2].setScaleY(0.0f);
                        }
                    }
                    if (!z) {
                        colorPicker$RadioButtonArr[i2].setTranslationX(i3);
                    }
                    colorPicker$RadioButtonArr[i2].setTag(2131296463, null);
                }
                i3 = dd8.v(13.0f, pm.M(f5), i3);
                i2++;
                f3 = f5;
            } else {
                return;
            }
        }
    }

    public int getColor() {
        float[] fArr = this.R;
        float f = fArr[0];
        float[] fArr2 = this.S;
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        fArr2[2] = getBrightness();
        return (Color.HSVToColor(fArr2) & 16777215) | (-16777216);
    }

    public final void h() {
        float f;
        float f2;
        e7 e7Var = this.J;
        if (e7Var == null) {
            return;
        }
        if (e7Var.getTag() != null) {
            f = 0.0f;
        } else {
            f = this.d0;
        }
        if (e7Var.getTag() != null) {
            f2 = 1.0f;
        } else {
            f2 = this.e0;
        }
        float[] fArr = this.R;
        float f3 = fArr[2];
        if (f == 0.0f && f2 == 1.0f) {
            this.f0 = 0.0f;
            this.g0 = 1.0f;
            return;
        }
        fArr[2] = 1.0f;
        int HSVToColor = Color.HSVToColor(fArr);
        fArr[2] = f3;
        float B = pm.B(HSVToColor);
        float max = Math.max(0.0f, Math.min(f / B, 1.0f));
        this.f0 = max;
        this.g0 = Math.max(max, Math.min(f2 / B, 1.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        int M = pm.M(45.0f);
        float f2 = M;
        canvas.drawBitmap(this.s, 0.0f, f2, (Paint) null);
        int height = this.s.getHeight() + M;
        Paint paint = this.e;
        canvas.drawRect(0.0f, f2, getMeasuredWidth(), M + 1, paint);
        canvas.drawRect(0.0f, height - 1, getMeasuredWidth(), height, paint);
        float[] fArr = this.R;
        float f3 = fArr[0];
        float[] fArr2 = this.S;
        fArr2[0] = f3;
        fArr2[1] = fArr[1];
        fArr2[2] = 1.0f;
        int measuredWidth = (int) ((fArr[0] * getMeasuredWidth()) / 360.0f);
        int A = (int) of4.A(1.0f, fArr[1], this.s.getHeight(), f2);
        if (!this.U) {
            int M2 = pm.M(16.0f);
            float interpolation = t43.g.getInterpolation(this.b0);
            if (measuredWidth < M2) {
                measuredWidth = (int) (((M2 - measuredWidth) * interpolation) + measuredWidth);
            } else if (measuredWidth > getMeasuredWidth() - M2) {
                measuredWidth = (int) (measuredWidth - ((measuredWidth - (getMeasuredWidth() - M2)) * interpolation));
            }
            if (A < M + M2) {
                A = (int) ((interpolation * (i - A)) + A);
            } else if (A > (this.s.getHeight() + M) - M2) {
                A = (int) (A - (interpolation * (A - ((this.s.getHeight() + M) - M2))));
            }
        }
        b(canvas, measuredWidth, A, Color.HSVToColor(fArr2), false);
        RectF rectF = this.n;
        rectF.set(pm.M(22.0f), pm.M(26.0f) + height, getMeasuredWidth() - pm.M(22.0f), pm.M(34.0f) + height);
        LinearGradient linearGradient = this.T;
        Paint paint2 = this.c;
        if (linearGradient == null) {
            fArr2[2] = this.f0;
            int HSVToColor = Color.HSVToColor(fArr2);
            fArr2[2] = this.g0;
            int HSVToColor2 = Color.HSVToColor(fArr2);
            float f4 = rectF.left;
            float f5 = rectF.top;
            LinearGradient linearGradient2 = new LinearGradient(f4, f5, rectF.right, f5, new int[]{HSVToColor2, HSVToColor}, (float[]) null, Shader.TileMode.CLAMP);
            this.T = linearGradient2;
            paint2.setShader(linearGradient2);
        }
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint2);
        if (this.f0 == this.g0) {
            f = 0.5f;
        } else {
            float brightness = getBrightness();
            float f6 = this.f0;
            f = (brightness - f6) / (this.g0 - f6);
        }
        b(canvas, (int) ((rectF.width() * (1.0f - f)) + rectF.left), (int) rectF.centerY(), getColor(), true);
        if (!this.U && this.b0 < 1.0f) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.c0;
            this.c0 = elapsedRealtime;
            float f7 = (((float) j) / 180.0f) + this.b0;
            this.b0 = f7;
            if (f7 > 1.0f) {
                this.b0 = 1.0f;
            }
            invalidate();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g(getMeasuredWidth(), null, false);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.Q != i) {
            this.Q = i;
            int M = pm.M(180.0f);
            Bitmap createBitmap = Bitmap.createBitmap(i, M, Bitmap.Config.ARGB_8888);
            float f = i;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            float f2 = M;
            ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, M / 3, 0.0f, f2, new int[]{-1, 0}, (float[]) null, tileMode), new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536}, (float[]) null, tileMode), PorterDuff.Mode.MULTIPLY);
            Paint paint = this.b;
            paint.setShader(composeShader);
            new Canvas(createBitmap).drawRect(0.0f, 0.0f, f, f2, paint);
            this.s = createBitmap;
            this.T = null;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.q.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setHasChanges(boolean z) {
        Integer num;
        float f;
        TextView textView = this.L;
        Object tag = textView.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        if (this.J.getTag() == null) {
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            textView.setTag(num);
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            if (z) {
                textView.setVisibility(0);
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(textView, View.ALPHA, f));
            animatorSet.addListener(new a8(this, z, (byte) 21));
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(180L);
            animatorSet.start();
        }
    }

    public void setMaxBrightness(float f) {
        this.e0 = f;
        h();
    }

    public void setMinBrightness(float f) {
        this.d0 = f;
        h();
    }

    public void setResourcesProvider(wue wueVar) {
        this.h0 = wueVar;
    }

    @Override
    public final void updateColors() {
        t7 t7Var = this.M;
        if (t7Var != null) {
            try {
                int u0 = ave.u0(ave.A6, this.h0);
                if (u0 != this.i0) {
                    this.i0 = u0;
                    t7Var.setIconColor(u0);
                }
                t7Var.P(ave.u0(ave.y8, this.h0), false);
                t7Var.P(ave.u0(ave.z8, this.h0), true);
                t7Var.J(ave.u0(ave.A8, this.h0));
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.I;
        if (editTextBoldCursorArr != null) {
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setCursorColor(ave.u0(ave.A6, this.h0));
                    editTextBoldCursorArr[i].setHeaderHintColor(ave.u0(ave.F6, this.h0));
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
