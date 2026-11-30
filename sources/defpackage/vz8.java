package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vz8 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public jha K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public tz8 b;
    public s66 c;
    public LinearLayout d;
    public efa[] e;
    public xnb[] f;
    public gpb h;
    public gpb n;
    public yna r;
    public q49[] s;
    public int w;
    public pz8 x;
    public String y;

    public vz8() {
        super(null);
        this.e = new efa[3];
        this.f = new xnb[2];
        this.s = new q49[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new qz8(this, (byte) 0);
        this.K = new jha(pz8.i);
        this.J = true;
    }

    public final void X(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        boolean z2;
        int i;
        if (this.h != null && this.r != null && (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) != null && editTextBoldCursorArr[1] != null) {
            if (this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(m1d.l(editTextBoldCursor.getText().toString())) || m1d.f(this.a[4].getText().toString()) == null)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.G != z2) {
                ValueAnimator valueAnimator = this.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                } else if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.H = ofFloat;
                    ofFloat.setDuration(200L);
                    this.H.addUpdateListener(new i08(this, (byte) 22));
                }
                float f = 1.0f;
                if (z) {
                    float[] fArr = this.F;
                    fArr[0] = this.E;
                    if (!z2) {
                        f = 0.0f;
                    }
                    fArr[1] = f;
                    this.H.start();
                } else {
                    if (!z2) {
                        f = 0.0f;
                    }
                    this.E = f;
                    TextView textView = this.h.getTextView();
                    if (z2) {
                        i = pqb.q6;
                    } else {
                        i = pqb.z6;
                    }
                    nrb.X(textView, i, null);
                }
                this.h.setEnabled(z2);
                this.r.a(z2, z);
                this.G = z2;
            }
        }
    }

    public final void Y(int i, boolean z, vf7 vf7Var) {
        boolean z2;
        boolean z3;
        q49[] q49VarArr = this.s;
        xnb[] xnbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            boolean z4 = true;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) t43.f).setDuration(250L);
                if (vf7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(vf7Var, (byte) 2));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                xnbVarArr[0].setVisibility(0);
                xnbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                xnbVarArr[0].setVisibility(8);
                xnbVarArr[1].setVisibility(0);
                xnbVarArr[1].setText(sc6.M0(2131743424, null) + "\n\n" + sc6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                xnbVarArr[0].setVisibility(8);
                xnbVarArr[1].setVisibility(0);
                xnbVarArr[1].setText(sc6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            q49 q49Var = q49VarArr[0];
            if (this.w == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            q49Var.a(z2, z);
            q49 q49Var2 = q49VarArr[1];
            if (this.w == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            q49Var2.a(z3, z);
            q49 q49Var3 = q49VarArr[2];
            if (this.w != 3) {
                z4 = false;
            }
            q49Var3.a(z4, z);
            X(z);
        }
    }

    public final void Z(Context context, String str) {
        r09 r09Var = new r09(context, sc6.M0(2131745168, null), str, sc6.M0(2131746223, null), true);
        r09Var.q1.setImageBitmap(xib.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, 2131624170)));
        showDialog(r09Var);
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz8.a0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.h7));
        hashSet.add(Integer.valueOf(pqb.g7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = pqb.w0(null, pqb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a != null) {
                pqb.u0(pqb.H6);
                pqb.u0(pqb.G6);
                pqb.u0(pqb.L6);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                    if (i < editTextBoldCursorArr.length) {
                        EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                        if (editTextBoldCursor != null) {
                            nrb.l(editTextBoldCursor, 34, pqb.H6, null);
                            nrb.v(this.a[i], pqb.G6, null);
                            nrb.z(this.a[i], pqb.L6, null);
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        xnb[] xnbVarArr = this.f;
        jha jhaVar = this.K;
        efa[] efaVarArr = this.e;
        q49[] q49VarArr = this.s;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(sc6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 6));
        this.r = this.simpleActionBar.u(sc6.M0(2131745666, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new s66(context);
        ?? y0aVar = new y0a(context, this.c, this.resourceProvider, true);
        this.b = y0aVar;
        y0aVar.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, pqb.w0(null, pqb.s8, false));
        int i2 = -1;
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final vz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                vz8 vz8Var = this.b;
                switch (b) {
                    case 0:
                        vz8Var.Y(pz8.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        pz8 pz8Var = vz8Var.x;
                        if (pz8Var != null) {
                            int i3 = pz8Var.a;
                            int i4 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = vz8Var.a;
                                if (i4 < editTextBoldCursorArr.length) {
                                    if ((i3 != 1 || i4 != 4) && (i3 != 2 || (i4 != 2 && i4 != 3))) {
                                        if (i4 == 0) {
                                            str = vz8Var.x.b;
                                        } else if (i4 == 1) {
                                            int i5 = vz8Var.x.c;
                                            if (i5 != 0) {
                                                str = Integer.toString(i5);
                                            }
                                            str = null;
                                        } else if (i4 == 2) {
                                            str = vz8Var.x.d;
                                        } else if (i4 == 3) {
                                            str = vz8Var.x.e;
                                        } else {
                                            if (i4 == 4) {
                                                str = vz8Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                vz8Var.a[i4].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                vz8Var.a[i4].setText(str);
                                            }
                                        } else {
                                            vz8Var.a[i4].setText((CharSequence) null);
                                        }
                                    }
                                    i4++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    vz8Var.Y(i3, true, new vf7(vz8Var, i3, (byte) 11));
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        };
        int i3 = 0;
        while (i3 < 3) {
            int f2 = pz8.f(i3);
            q49 q49Var = new q49(context, null);
            q49VarArr[i3] = q49Var;
            nrb.R(q49Var, pqb.L0(true), nrb.M(pqb.d6), nrb.M(pqb.i6), null);
            q49VarArr[i3].setTag(Integer.valueOf(i3));
            if (i3 == 0) {
                q49 q49Var2 = q49VarArr[i3];
                String M0 = sc6.M0(2131743429, null);
                if (f2 == this.w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                q49Var2.c(M0, z3, true);
            } else if (i3 == 1) {
                q49 q49Var3 = q49VarArr[i3];
                String M02 = sc6.M0(2131743426, null);
                if (f2 == this.w) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q49Var3.c(M02, z2, true);
            } else {
                q49 q49Var4 = q49VarArr[i3];
                String M03 = sc6.M0(2131743420, null);
                if (f2 == this.w) {
                    z = true;
                } else {
                    z = false;
                }
                q49Var4.c(M03, z, false);
            }
            this.c.addView(q49VarArr[i3], que.o(-1, 50));
            q49VarArr[i3].setOnClickListener(onClickListener);
            i3++;
            i2 = -1;
        }
        efa efaVar = new efa(context, (ck9) null);
        efaVarArr[0] = efaVar;
        this.c.addView(efaVar, que.o(i2, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, que.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        for (int i5 = 5; i4 < i5; i5 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, que.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            nrb.A(this.a[i4], pqb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i6 = pqb.G6;
            nrb.X(editTextBoldCursor, i6, null);
            this.a[i4].setBackground(null);
            nrb.v(this.a[i4], i6, null);
            this.a[i4].setCursorSize(gl.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            if (sc6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            editTextBoldCursor2.setGravity(i | 16);
            nrb.z(this.a[i4], pqb.L6, null);
            this.a[i4].setTransformHintToHeader(true);
            nrb.F(this.a[i4], pqb.k6, pqb.l6, pqb.p7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new uz8(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new uz8(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(129);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new uz8(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                this.a[i4].setHintText(sc6.M0(2131743431, null));
                                this.a[i4].setText(jhaVar.a.f);
                            }
                        } else {
                            this.a[i4].setHintText(sc6.M0(2131743434, null));
                            this.a[i4].setText(jhaVar.a.e);
                        }
                    } else {
                        this.a[i4].setHintText(sc6.M0(2131743421, null));
                        this.a[i4].setText(jhaVar.a.d);
                    }
                } else {
                    this.a[i4].setHintText(sc6.M0(2131743433, null));
                    this.a[i4].setText(Integer.toString(jhaVar.a.c));
                }
            } else {
                this.a[i4].setHintText(sc6.M0(2131743438, null));
                this.a[i4].setText(jhaVar.a.b);
            }
            EditTextBoldCursor editTextBoldCursor3 = this.a[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.a[i4].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.a[i4];
            if (i4 == 0) {
                f = 12.0f;
            } else {
                f = 0.0f;
            }
            frameLayout2.addView(editTextBoldCursor4, que.d(-1, -1.0f, 51, 17.0f, f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new j(this, (byte) 19));
            i4++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            xnb xnbVar = new xnb(context);
            xnbVarArr[i7] = xnbVar;
            if (i7 == 0) {
                xnbVar.setText(sc6.M0(2131743435, null));
            } else {
                xnbVar.setText(sc6.M0(2131743424, null) + "\n\n" + sc6.M0(2131743423, null));
                xnbVarArr[i7].setVisibility(8);
            }
            this.c.addView(xnbVarArr[i7], que.o(-1, -2));
        }
        gpb gpbVar = new gpb(this.fragmentView.getContext());
        this.n = gpbVar;
        hf0 L0 = pqb.L0(true);
        int i8 = pqb.d6;
        jrb M = nrb.M(i8);
        int i9 = pqb.i6;
        jrb M2 = nrb.M(i9);
        gpbVar.setBackground(L0);
        nrb.j(gpbVar, L0, M, M2, null);
        this.n.b(sc6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i10 = pqb.q6;
        nrb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final vz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                String str;
                byte b = r2;
                vz8 vz8Var = this.b;
                switch (b) {
                    case 0:
                        vz8Var.Y(pz8.f(((Integer) view.getTag()).intValue()), true, null);
                        return;
                    default:
                        pz8 pz8Var = vz8Var.x;
                        if (pz8Var != null) {
                            int i32 = pz8Var.a;
                            int i42 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = vz8Var.a;
                                if (i42 < editTextBoldCursorArr2.length) {
                                    if ((i32 != 1 || i42 != 4) && (i32 != 2 || (i42 != 2 && i42 != 3))) {
                                        if (i42 == 0) {
                                            str = vz8Var.x.b;
                                        } else if (i42 == 1) {
                                            int i52 = vz8Var.x.c;
                                            if (i52 != 0) {
                                                str = Integer.toString(i52);
                                            }
                                            str = null;
                                        } else if (i42 == 2) {
                                            str = vz8Var.x.d;
                                        } else if (i42 == 3) {
                                            str = vz8Var.x.e;
                                        } else {
                                            if (i42 == 4) {
                                                str = vz8Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                vz8Var.a[i42].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                vz8Var.a[i42].setText(str);
                                            }
                                        } else {
                                            vz8Var.a[i42].setText((CharSequence) null);
                                        }
                                    }
                                    i42++;
                                } else {
                                    EditTextBoldCursor editTextBoldCursor5 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                                    vz8Var.Y(i32, true, new vf7(vz8Var, i32, (byte) 11));
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        });
        this.c.addView(this.n, 0, que.o(-1, -2));
        this.n.setVisibility(8);
        efa efaVar2 = new efa(this.fragmentView.getContext(), (ck9) null);
        efaVarArr[2] = efaVar2;
        this.c.addView(efaVar2, 1, que.o(-1, -2));
        efaVarArr[2].setVisibility(8);
        gpb gpbVar2 = new gpb(context);
        this.h = gpbVar2;
        hf0 L02 = pqb.L0(true);
        jrb M3 = nrb.M(i8);
        jrb M4 = nrb.M(i9);
        gpbVar2.setBackground(L02);
        nrb.j(gpbVar2, L02, M3, M4, null);
        this.h.b(sc6.M0(2131745179, null), false);
        nrb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, que.o(-1, -2));
        this.h.setOnClickListener(new sz8(this, context, (byte) 0));
        efa efaVar3 = new efa(context, (ck9) null);
        efaVarArr[1] = efaVar3;
        this.c.addView(efaVar3, que.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        X(false);
        this.w = 0;
        Y(jhaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        a0();
        return this.fragmentView;
    }

    @Override
    public final y0a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        arrayList.add(new prb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new prb(editTextBoldCursorArr[i2], 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.H6));
                arrayList.add(new prb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.L6));
                i2++;
            }
        } else {
            arrayList.add(new prb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
            arrayList.add(new prb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.H6));
        }
        arrayList.add(new prb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        int i3 = 0;
        while (true) {
            efa[] efaVarArr = this.e;
            if (i3 >= efaVarArr.length) {
                break;
            }
            efa efaVar = efaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.I.removePrimaryClipChangedListener(this.M);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        a0();
    }

    @Override
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        int i;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                TextView textView = this.h.getTextView();
                if (this.G) {
                    i = pqb.q6;
                } else {
                    i = pqb.z6;
                }
                nrb.X(textView, i, null);
            }
            b0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            gl.F3(this.a[0]);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
