package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.WallpapersListActivity;
public class ThemeEditorView {
    public static volatile ThemeEditorView p;
    public boolean a;
    public s c;
    public Activity d;
    public ArrayList e;
    public int f;
    public WindowManager.LayoutParams i;
    public WindowManager j;
    public DecelerateInterpolator k;
    public SharedPreferences l;
    public dn2 m;
    public EditorAlert n;
    public ysb o;
    public final woa b = new woa(this, (byte) 9);
    public final int g = gl.M(54.0f);
    public final int h = gl.M(54.0f);

    public class EditorAlert extends yx0 {
        public static final int C1 = 0;
        public boolean A1;
        public final b0 h1;
        public final v i1;
        public final FrameLayout j1;
        public final j44 k1;
        public final h0 l1;
        public final a86 m1;
        public final c0 n1;
        public final d0 o1;
        public final FrameLayout p1;
        public final FrameLayout q1;
        public final View[] r1;
        public final AnimatorSet[] s1;
        public final Drawable t1;
        public int u1;
        public int v1;
        public int w1;
        public boolean x1;
        public AnimatorSet y1;
        public boolean z1;

        public EditorAlert(Context context, ArrayList arrayList) {
            super(context, true);
            this.r1 = new View[2];
            this.s1 = new AnimatorSet[2];
            this.t1 = m00.e(context, 2131232747);
            u uVar = new u(this, context);
            this.b = uVar;
            uVar.setWillNotDraw(false);
            ViewGroup viewGroup = this.b;
            int i = this.s0;
            viewGroup.setPadding(i, 0, i, 0);
            FrameLayout frameLayout = new FrameLayout(context);
            this.j1 = frameLayout;
            frameLayout.setBackgroundColor(-1);
            h0 h0Var = new h0(this, context);
            this.l1 = h0Var;
            frameLayout.addView(h0Var, rxe.e(-1, -1, 51));
            v vVar = new v(this, context);
            this.i1 = vVar;
            vVar.setSelectorDrawableColor(251658240);
            float f = 48.0f;
            vVar.setPadding(0, 0, 0, gl.M(48.0f));
            vVar.setClipToPadding(false);
            getContext();
            a86 a86Var = new a86();
            this.m1 = a86Var;
            vVar.setLayoutManager(a86Var);
            vVar.setHorizontalScrollBarEnabled(false);
            vVar.setVerticalScrollBarEnabled(false);
            this.b.addView(vVar, rxe.e(-1, -1, 51));
            ?? yb9Var = new yb9();
            yb9Var.d = new ArrayList();
            yb9Var.c = context;
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ztb ztbVar = (ztb) arrayList.get(i2);
                int i3 = ztbVar.e;
                float f2 = f;
                ArrayList arrayList2 = (ArrayList) hashMap.get(Integer.valueOf(i3));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    hashMap.put(Integer.valueOf(i3), arrayList2);
                    yb9Var.d.add(arrayList2);
                }
                arrayList2.add(ztbVar);
                i2++;
                f = f2;
            }
            float f3 = f;
            if (Build.VERSION.SDK_INT >= 26) {
                int i4 = zsb.a7;
                if (!hashMap.containsKey(Integer.valueOf(i4))) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i4));
                    yb9Var.d.add(arrayList3);
                }
            }
            this.n1 = yb9Var;
            vVar.setAdapter(yb9Var);
            this.o1 = new d0(this, context);
            this.i1.setGlowColor(-657673);
            this.i1.setItemAnimator(null);
            this.i1.setLayoutAnimation(null);
            this.i1.setOnItemClickListener(new h89(this, (byte) 21));
            this.i1.setOnScrollListener(new w(this));
            j44 j44Var = new j44(context, null);
            this.k1 = j44Var;
            j44Var.setShowAtCenter(true);
            j44Var.c();
            j44Var.setText(ue6.M0(2131747890, null));
            this.i1.setEmptyView(j44Var);
            this.b.addView(j44Var, rxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
            layoutParams.topMargin = gl.M(58.0f);
            this.r1[0] = new View(context);
            this.r1[0].setBackgroundColor(301989888);
            this.r1[0].setAlpha(0.0f);
            this.r1[0].setTag(1);
            this.b.addView(this.r1[0], layoutParams);
            this.b.addView(this.j1, rxe.e(-1, 58, 51));
            b0 b0Var = new b0(this, context);
            this.h1 = b0Var;
            b0Var.setVisibility(8);
            this.b.addView(b0Var, rxe.e(-1, -1, 1));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, gl.f1(), 83);
            layoutParams2.bottomMargin = gl.M(f3);
            this.r1[1] = new View(context);
            this.r1[1].setBackgroundColor(301989888);
            this.b.addView(this.r1[1], layoutParams2);
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.p1 = frameLayout2;
            frameLayout2.setBackgroundColor(-1);
            this.b.addView(frameLayout2, rxe.e(-1, 48, 83));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-15095832);
            textView.setGravity(17);
            textView.setBackgroundDrawable(zsb.f0(788529152, 0, -1));
            textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView.setText(ue6.M0(2131751997, null).toUpperCase());
            textView.setTypeface(gl.o());
            frameLayout2.addView(textView, rxe.e(-2, -1, 51));
            textView.setOnClickListener(new View.OnClickListener(this) {
                public final ThemeEditorView.EditorAlert b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ThemeEditorView.EditorAlert editorAlert = this.b;
                    switch (b) {
                        case 0:
                            int i5 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            zsb.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                ztb ztbVar2 = (ztb) themeEditorView2.e.get(i8);
                                ztbVar2.e(ztbVar2.h, ztbVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                ztb ztbVar3 = (ztb) themeEditorView3.e.get(i10);
                                ztbVar3.e(zsb.D0(ztbVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setTextColor(-15095832);
            textView2.setGravity(17);
            textView2.setBackgroundDrawable(zsb.f0(788529152, 0, -1));
            textView2.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView2.setText(ue6.M0(2131745652, null).toUpperCase());
            textView2.setTypeface(gl.o());
            frameLayout2.addView(textView2, rxe.e(-2, -1, 53));
            textView2.setOnClickListener(new View.OnClickListener(this) {
                public final ThemeEditorView.EditorAlert b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ThemeEditorView.EditorAlert editorAlert = this.b;
                    switch (b) {
                        case 0:
                            int i5 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            zsb.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                ztb ztbVar2 = (ztb) themeEditorView2.e.get(i8);
                                ztbVar2.e(ztbVar2.h, ztbVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                ztb ztbVar3 = (ztb) themeEditorView3.e.get(i10);
                                ztbVar3.e(zsb.D0(ztbVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.q1 = frameLayout3;
            frameLayout3.setVisibility(8);
            frameLayout3.setBackgroundColor(-1);
            this.b.addView(frameLayout3, rxe.e(-1, 48, 83));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            textView3.setTextColor(-15095832);
            textView3.setGravity(17);
            textView3.setBackgroundDrawable(zsb.f0(788529152, 0, -1));
            textView3.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView3.setText(ue6.M0(2131752562, null).toUpperCase());
            textView3.setTypeface(gl.o());
            frameLayout3.addView(textView3, rxe.e(-2, -1, 51));
            textView3.setOnClickListener(new View.OnClickListener(this) {
                public final ThemeEditorView.EditorAlert b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ThemeEditorView.EditorAlert editorAlert = this.b;
                    switch (b) {
                        case 0:
                            int i5 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            zsb.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                ztb ztbVar2 = (ztb) themeEditorView2.e.get(i8);
                                ztbVar2.e(ztbVar2.h, ztbVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                ztb ztbVar3 = (ztb) themeEditorView3.e.get(i10);
                                ztbVar3.e(zsb.D0(ztbVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            frameLayout3.addView(linearLayout, rxe.e(-2, -1, 53));
            TextView textView4 = new TextView(context);
            textView4.setTextSize(1, 14.0f);
            textView4.setTextColor(-15095832);
            textView4.setGravity(17);
            textView4.setBackgroundDrawable(zsb.f0(788529152, 0, -1));
            textView4.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView4.setText(ue6.M0(2131751557, null).toUpperCase());
            textView4.setTypeface(gl.o());
            linearLayout.addView(textView4, rxe.e(-2, -1, 51));
            textView4.setOnClickListener(new View.OnClickListener(this) {
                public final ThemeEditorView.EditorAlert b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ThemeEditorView.EditorAlert editorAlert = this.b;
                    switch (b) {
                        case 0:
                            int i5 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            zsb.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                ztb ztbVar2 = (ztb) themeEditorView2.e.get(i8);
                                ztbVar2.e(ztbVar2.h, ztbVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                ztb ztbVar3 = (ztb) themeEditorView3.e.get(i10);
                                ztbVar3.e(zsb.D0(ztbVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            TextView textView5 = new TextView(context);
            textView5.setTextSize(1, 14.0f);
            textView5.setTextColor(-15095832);
            textView5.setGravity(17);
            textView5.setBackgroundDrawable(zsb.f0(788529152, 0, -1));
            textView5.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            textView5.setText(ue6.M0(2131745666, null).toUpperCase());
            textView5.setTypeface(gl.o());
            linearLayout.addView(textView5, rxe.e(-2, -1, 51));
            textView5.setOnClickListener(new View.OnClickListener(this) {
                public final ThemeEditorView.EditorAlert b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ThemeEditorView.EditorAlert editorAlert = this.b;
                    switch (b) {
                        case 0:
                            int i5 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            zsb.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                ztb ztbVar2 = (ztb) themeEditorView2.e.get(i8);
                                ztbVar2.e(ztbVar2.h, ztbVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.C1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                ztb ztbVar3 = (ztb) themeEditorView3.e.get(i10);
                                ztbVar3.e(zsb.D0(ztbVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.C1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
        }

        @Override
        public final boolean A() {
            return false;
        }

        public final void A0(boolean z) {
            ?? r6;
            j44 j44Var = this.k1;
            View[] viewArr = this.r1;
            FrameLayout frameLayout = this.j1;
            FrameLayout frameLayout2 = this.p1;
            FrameLayout frameLayout3 = this.q1;
            b0 b0Var = this.h1;
            ThemeEditorView themeEditorView = ThemeEditorView.this;
            v vVar = this.i1;
            if (z) {
                this.x1 = true;
                b0Var.setVisibility(0);
                frameLayout3.setVisibility(0);
                b0Var.setAlpha(0.0f);
                frameLayout3.setAlpha(0.0f);
                this.w1 = this.u1;
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(b0Var, property, 1.0f), ObjectAnimator.ofFloat(frameLayout3, property, 1.0f), ObjectAnimator.ofFloat(vVar, property, 0.0f), ObjectAnimator.ofFloat(frameLayout, property, 0.0f), ObjectAnimator.ofFloat(viewArr[0], property, 0.0f), ObjectAnimator.ofFloat(j44Var, property, 0.0f), ObjectAnimator.ofFloat(frameLayout2, property, 0.0f), ObjectAnimator.ofInt(this, "scrollOffsetY", vVar.getPaddingTop()));
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(themeEditorView.k);
                animatorSet.addListener(new y(this));
                animatorSet.start();
                return;
            }
            float f = 0.0f;
            Activity activity = themeEditorView.d;
            if (activity != null) {
                r6 = 0;
                ((LaunchActivity) activity).y0(false);
            } else {
                r6 = 0;
            }
            zsb.v1(themeEditorView.o, r6, r6, r6);
            if (vVar.getAdapter() == this.n1) {
                gl.u1(getCurrentFocus());
            }
            this.x1 = true;
            vVar.setVisibility(r6);
            frameLayout2.setVisibility(r6);
            this.l1.setVisibility(r6);
            vVar.setAlpha(0.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            Property property2 = View.ALPHA;
            float[] fArr = new float[1];
            fArr[r6] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b0Var, property2, fArr);
            float[] fArr2 = new float[1];
            fArr2[r6] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout3, property2, fArr2);
            float[] fArr3 = new float[1];
            fArr3[r6] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vVar, property2, fArr3);
            char c = r6;
            float[] fArr4 = new float[1];
            fArr4[c] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(frameLayout, property2, fArr4);
            View view = viewArr[c];
            if (view.getTag() == null) {
                f = 1.0f;
            }
            float[] fArr5 = new float[1];
            fArr5[c] = f;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view, property2, fArr5);
            float[] fArr6 = new float[1];
            fArr6[c] = 1.0f;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(j44Var, property2, fArr6);
            float[] fArr7 = new float[1];
            fArr7[c] = 1.0f;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(frameLayout2, property2, fArr7);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollOffsetY", this.w1);
            Animator[] animatorArr = new Animator[8];
            animatorArr[c] = ofFloat;
            animatorArr[1] = ofFloat2;
            animatorArr[2] = ofFloat3;
            animatorArr[3] = ofFloat4;
            animatorArr[4] = ofFloat5;
            animatorArr[5] = ofFloat6;
            animatorArr[6] = ofFloat7;
            animatorArr[7] = ofInt;
            animatorSet2.playTogether(animatorArr);
            animatorSet2.setDuration(150L);
            animatorSet2.setInterpolator(themeEditorView.k);
            animatorSet2.addListener(new z(this));
            animatorSet2.start();
            vVar.getAdapter().g(themeEditorView.f);
        }

        public final void B0() {
            int paddingTop;
            v vVar = this.i1;
            if (vVar.getChildCount() > 0 && vVar.getVisibility() == 0 && !this.x1) {
                int i = 0;
                View childAt = vVar.getChildAt(0);
                ab9 ab9Var = (ab9) vVar.H(childAt);
                if (vVar.getVisibility() == 0 && !this.x1) {
                    paddingTop = childAt.getTop() - gl.M(8.0f);
                } else {
                    paddingTop = vVar.getPaddingTop();
                }
                if (paddingTop > (-gl.M(1.0f)) && ab9Var != null && ab9Var.b() == 0) {
                    z0(false);
                    i = paddingTop;
                } else {
                    z0(true);
                }
                if (this.u1 != i) {
                    setScrollOffsetY(i);
                }
            }
        }

        @Override
        public final void F() {
            super.F();
            h0 h0Var = this.l1;
            if (h0Var.b.isFocused()) {
                gl.u1(h0Var.b);
            }
        }

        public int getScrollOffsetY() {
            return this.u1;
        }

        public void setScrollOffsetY(int i) {
            this.u1 = i;
            this.i1.setTopGlowOffset(i);
            this.j1.setTranslationY(this.u1);
            this.h1.setTranslationY(this.u1);
            this.k1.setTranslationY(this.u1);
            this.b.invalidate();
        }

        public final int y0() {
            v vVar = this.i1;
            if (vVar.getChildCount() != 0) {
                int i = 0;
                View childAt = vVar.getChildAt(0);
                ab9 ab9Var = (ab9) vVar.H(childAt);
                if (ab9Var != null) {
                    int paddingTop = vVar.getPaddingTop();
                    if (ab9Var.b() == 0 && childAt.getTop() >= 0) {
                        i = childAt.getTop();
                    }
                    return paddingTop - i;
                }
                return -1000;
            }
            return -1000;
        }

        public final void z0(boolean z) {
            Integer num;
            float f;
            View[] viewArr = this.r1;
            if (z) {
                if (viewArr[0].getTag() == null) {
                    return;
                }
            } else if (viewArr[0].getTag() != null) {
                return;
            }
            View view = viewArr[0];
            if (z) {
                num = null;
            } else {
                num = 1;
            }
            view.setTag(num);
            if (z) {
                viewArr[0].setVisibility(0);
            }
            AnimatorSet[] animatorSetArr = this.s1;
            AnimatorSet animatorSet = animatorSetArr[0];
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[0] = animatorSet2;
            View view2 = viewArr[0];
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view2, property, f));
            animatorSetArr[0].setDuration(150L);
            animatorSetArr[0].addListener(new x(this, z));
            animatorSetArr[0].start();
        }
    }

    public static int b(float f, int i, int i2, boolean z) {
        int i3;
        int round;
        if (z) {
            i3 = gl.q.x;
        } else {
            i3 = gl.q.y - i2;
            i2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        }
        int i4 = i3 - i2;
        if (i == 0) {
            round = gl.M(10.0f);
        } else if (i == 1) {
            round = i4 - gl.M(10.0f);
        } else {
            round = Math.round((i4 - gl.M(20.0f)) * f) + gl.M(10.0f);
        }
        if (!z) {
            return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + round;
        }
        return round;
    }

    public final void a() {
        s sVar;
        this.m.getClass();
        if (this.d != null && (sVar = this.c) != null) {
            try {
                this.j.removeViewImmediate(sVar);
                this.c = null;
            } catch (Exception e) {
                zd4.g(e, false);
            }
            try {
                EditorAlert editorAlert = this.n;
                if (editorAlert != null) {
                    editorAlert.dismiss();
                    this.n = null;
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            this.d = null;
            p = null;
        }
    }

    public final void c() {
        if (!this.a) {
            this.a = true;
            gl.d3(this.b);
        }
    }

    public final void d(Activity activity, ysb ysbVar) {
        if (p != null) {
            p.a();
        }
        this.o = ysbVar;
        this.c = new s(this, activity);
        this.j = (WindowManager) activity.getSystemService("window");
        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0);
        this.l = sharedPreferences;
        int i = sharedPreferences.getInt("sidex", 1);
        int i2 = this.l.getInt("sidey", 0);
        float f = this.l.getFloat("px", 0.0f);
        float f2 = this.l.getFloat("py", 0.0f);
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.i = layoutParams;
            int i3 = this.g;
            layoutParams.width = i3;
            layoutParams.height = this.h;
            layoutParams.x = b(f, i, i3, true);
            this.i.y = b(f2, i2, this.h, false);
            WindowManager.LayoutParams layoutParams2 = this.i;
            layoutParams2.format = -3;
            layoutParams2.gravity = 51;
            layoutParams2.type = 99;
            layoutParams2.flags = 16777736;
            gl.t3(this.j, this.c, layoutParams2);
            this.j.addView(this.c, this.i);
            this.m = new dn2(activity, (WallpapersListActivity) null, new t(this));
            p = this;
            this.d = activity;
            e();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void e() {
        this.c.setBackgroundResource(2131232805);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c, View.SCALE_X, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c, View.SCALE_Y, 0.0f, 1.0f));
        animatorSet.setInterpolator(this.k);
        animatorSet.setDuration(150L);
        animatorSet.start();
    }

    public int getX() {
        return this.i.x;
    }

    public int getY() {
        return this.i.y;
    }

    public void setX(int i) {
        WindowManager.LayoutParams layoutParams = this.i;
        layoutParams.x = i;
        this.j.updateViewLayout(this.c, layoutParams);
    }

    public void setY(int i) {
        WindowManager.LayoutParams layoutParams = this.i;
        layoutParams.y = i;
        this.j.updateViewLayout(this.c, layoutParams);
    }
}
