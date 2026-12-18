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
    public t c;
    public Activity d;
    public ArrayList e;
    public int f;
    public WindowManager.LayoutParams i;
    public WindowManager j;
    public DecelerateInterpolator k;
    public SharedPreferences l;
    public pp2 m;
    public EditorAlert n;
    public i6c o;
    public final x1b b = new x1b(this, (byte) 8);
    public final int g = cm.M(54.0f);
    public final int h = cm.M(54.0f);

    public class EditorAlert extends jz0 {
        public static final int F1 = 0;
        public boolean A1;
        public AnimatorSet B1;
        public boolean C1;
        public boolean D1;
        public final c0 k1;
        public final w l1;
        public final FrameLayout m1;
        public final v84 n1;
        public final i0 o1;
        public final ug6 p1;
        public final d0 q1;
        public final e0 r1;
        public final FrameLayout s1;
        public final FrameLayout t1;
        public final View[] u1;
        public final AnimatorSet[] v1;
        public final Drawable w1;
        public int x1;
        public int y1;
        public int z1;

        public EditorAlert(Context context, ArrayList arrayList) {
            super(context, true);
            this.u1 = new View[2];
            this.v1 = new AnimatorSet[2];
            this.w1 = y40.e(context, 2131232759);
            v vVar = new v(this, context);
            this.b = vVar;
            vVar.setWillNotDraw(false);
            ViewGroup viewGroup = this.b;
            int i = this.v0;
            viewGroup.setPadding(i, 0, i, 0);
            FrameLayout frameLayout = new FrameLayout(context);
            this.m1 = frameLayout;
            frameLayout.setBackgroundColor(-1);
            i0 i0Var = new i0(this, context);
            this.o1 = i0Var;
            frameLayout.addView(i0Var, zdf.e(-1, -1, 51));
            w wVar = new w(this, context);
            this.l1 = wVar;
            wVar.setSelectorDrawableColor(251658240);
            float f = 48.0f;
            wVar.setPadding(0, 0, 0, cm.M(48.0f));
            wVar.setClipToPadding(false);
            getContext();
            ug6 ug6Var = new ug6();
            this.p1 = ug6Var;
            wVar.setLayoutManager(ug6Var);
            wVar.setHorizontalScrollBarEnabled(false);
            wVar.setVerticalScrollBarEnabled(false);
            this.b.addView(wVar, zdf.e(-1, -1, 51));
            ?? gn9Var = new gn9();
            gn9Var.d = new ArrayList();
            gn9Var.c = context;
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                o7c o7cVar = (o7c) arrayList.get(i2);
                int i3 = o7cVar.e;
                float f2 = f;
                ArrayList arrayList2 = (ArrayList) hashMap.get(Integer.valueOf(i3));
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    hashMap.put(Integer.valueOf(i3), arrayList2);
                    gn9Var.d.add(arrayList2);
                }
                arrayList2.add(o7cVar);
                i2++;
                f = f2;
            }
            float f3 = f;
            if (Build.VERSION.SDK_INT >= 26) {
                int i4 = j6c.U6;
                if (!hashMap.containsKey(Integer.valueOf(i4))) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i4));
                    gn9Var.d.add(arrayList3);
                }
            }
            this.q1 = gn9Var;
            wVar.setAdapter(gn9Var);
            this.r1 = new e0(this, context);
            this.l1.setGlowColor(-657673);
            this.l1.setItemAnimator(null);
            this.l1.setLayoutAnimation(null);
            this.l1.setOnItemClickListener(new fj9(this, (byte) 22));
            this.l1.setOnScrollListener(new x(this));
            v84 v84Var = new v84(context, null);
            this.n1 = v84Var;
            v84Var.setShowAtCenter(true);
            v84Var.c();
            v84Var.setText(on6.M0(2131747777, null));
            this.l1.setEmptyView(v84Var);
            this.b.addView(v84Var, zdf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 51);
            layoutParams.topMargin = cm.M(58.0f);
            this.u1[0] = new View(context);
            this.u1[0].setBackgroundColor(301989888);
            this.u1[0].setAlpha(0.0f);
            this.u1[0].setTag(1);
            this.b.addView(this.u1[0], layoutParams);
            this.b.addView(this.m1, zdf.e(-1, 58, 51));
            c0 c0Var = new c0(this, context);
            this.k1 = c0Var;
            c0Var.setVisibility(8);
            this.b.addView(c0Var, zdf.e(-1, -1, 1));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, cm.h1(), 83);
            layoutParams2.bottomMargin = cm.M(f3);
            this.u1[1] = new View(context);
            this.u1[1].setBackgroundColor(301989888);
            this.b.addView(this.u1[1], layoutParams2);
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.s1 = frameLayout2;
            frameLayout2.setBackgroundColor(-1);
            this.b.addView(frameLayout2, zdf.e(-1, 48, 83));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-15095832);
            textView.setGravity(17);
            textView.setBackgroundDrawable(j6c.c0(788529152, 0, -1));
            textView.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            textView.setText(on6.M0(2131751999, null).toUpperCase());
            textView.setTypeface(cm.o());
            frameLayout2.addView(textView, zdf.e(-2, -1, 51));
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
                            int i5 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            j6c.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                o7c o7cVar2 = (o7c) themeEditorView2.e.get(i8);
                                o7cVar2.e(o7cVar2.h, o7cVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                o7c o7cVar3 = (o7c) themeEditorView3.e.get(i10);
                                o7cVar3.e(j6c.C0(o7cVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            textView2.setTextColor(-15095832);
            textView2.setGravity(17);
            textView2.setBackgroundDrawable(j6c.c0(788529152, 0, -1));
            textView2.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            textView2.setText(on6.M0(2131745536, null).toUpperCase());
            textView2.setTypeface(cm.o());
            frameLayout2.addView(textView2, zdf.e(-2, -1, 53));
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
                            int i5 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            j6c.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                o7c o7cVar2 = (o7c) themeEditorView2.e.get(i8);
                                o7cVar2.e(o7cVar2.h, o7cVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                o7c o7cVar3 = (o7c) themeEditorView3.e.get(i10);
                                o7cVar3.e(j6c.C0(o7cVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.t1 = frameLayout3;
            frameLayout3.setVisibility(8);
            frameLayout3.setBackgroundColor(-1);
            this.b.addView(frameLayout3, zdf.e(-1, 48, 83));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 14.0f);
            textView3.setTextColor(-15095832);
            textView3.setGravity(17);
            textView3.setBackgroundDrawable(j6c.c0(788529152, 0, -1));
            textView3.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            textView3.setText(on6.M0(2131752564, null).toUpperCase());
            textView3.setTypeface(cm.o());
            frameLayout3.addView(textView3, zdf.e(-2, -1, 51));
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
                            int i5 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            j6c.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                o7c o7cVar2 = (o7c) themeEditorView2.e.get(i8);
                                o7cVar2.e(o7cVar2.h, o7cVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                o7c o7cVar3 = (o7c) themeEditorView3.e.get(i10);
                                o7cVar3.e(j6c.C0(o7cVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            frameLayout3.addView(linearLayout, zdf.e(-2, -1, 53));
            TextView textView4 = new TextView(context);
            textView4.setTextSize(1, 14.0f);
            textView4.setTextColor(-15095832);
            textView4.setGravity(17);
            textView4.setBackgroundDrawable(j6c.c0(788529152, 0, -1));
            textView4.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            textView4.setText(on6.M0(2131751559, null).toUpperCase());
            textView4.setTypeface(cm.o());
            linearLayout.addView(textView4, zdf.e(-2, -1, 51));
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
                            int i5 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            j6c.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                o7c o7cVar2 = (o7c) themeEditorView2.e.get(i8);
                                o7cVar2.e(o7cVar2.h, o7cVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                o7c o7cVar3 = (o7c) themeEditorView3.e.get(i10);
                                o7cVar3.e(j6c.C0(o7cVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
            TextView textView5 = new TextView(context);
            textView5.setTextSize(1, 14.0f);
            textView5.setTextColor(-15095832);
            textView5.setGravity(17);
            textView5.setBackgroundDrawable(j6c.c0(788529152, 0, -1));
            textView5.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            textView5.setText(on6.M0(2131745550, null).toUpperCase());
            textView5.setTypeface(cm.o());
            linearLayout.addView(textView5, zdf.e(-2, -1, 51));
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
                            int i5 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.dismiss();
                            return;
                        case 1:
                            int i6 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView = ThemeEditorView.this;
                            j6c.v1(themeEditorView.o, true, false, false);
                            editorAlert.setOnDismissListener(null);
                            editorAlert.dismiss();
                            try {
                                themeEditorView.j.removeView(themeEditorView.c);
                            } catch (Exception unused) {
                            }
                            themeEditorView.d = null;
                            return;
                        case 2:
                            int i7 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView2 = ThemeEditorView.this;
                            for (int i8 = 0; i8 < themeEditorView2.e.size(); i8++) {
                                o7c o7cVar2 = (o7c) themeEditorView2.e.get(i8);
                                o7cVar2.e(o7cVar2.h, o7cVar2.i[0], true);
                            }
                            themeEditorView2.c();
                            editorAlert.A0(false);
                            return;
                        case 3:
                            int i9 = ThemeEditorView.EditorAlert.F1;
                            ThemeEditorView themeEditorView3 = ThemeEditorView.this;
                            for (int i10 = 0; i10 < themeEditorView3.e.size(); i10++) {
                                o7c o7cVar3 = (o7c) themeEditorView3.e.get(i10);
                                o7cVar3.e(j6c.C0(o7cVar3.e), true, true);
                            }
                            themeEditorView3.c();
                            editorAlert.A0(false);
                            return;
                        default:
                            int i11 = ThemeEditorView.EditorAlert.F1;
                            editorAlert.A0(false);
                            return;
                    }
                }
            });
        }

        public final void A0(boolean z) {
            ?? r6;
            v84 v84Var = this.n1;
            View[] viewArr = this.u1;
            FrameLayout frameLayout = this.m1;
            FrameLayout frameLayout2 = this.s1;
            FrameLayout frameLayout3 = this.t1;
            c0 c0Var = this.k1;
            ThemeEditorView themeEditorView = ThemeEditorView.this;
            w wVar = this.l1;
            if (z) {
                this.A1 = true;
                c0Var.setVisibility(0);
                frameLayout3.setVisibility(0);
                c0Var.setAlpha(0.0f);
                frameLayout3.setAlpha(0.0f);
                this.z1 = this.x1;
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(c0Var, property, 1.0f), ObjectAnimator.ofFloat(frameLayout3, property, 1.0f), ObjectAnimator.ofFloat(wVar, property, 0.0f), ObjectAnimator.ofFloat(frameLayout, property, 0.0f), ObjectAnimator.ofFloat(viewArr[0], property, 0.0f), ObjectAnimator.ofFloat(v84Var, property, 0.0f), ObjectAnimator.ofFloat(frameLayout2, property, 0.0f), ObjectAnimator.ofInt(this, "scrollOffsetY", wVar.getPaddingTop()));
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(themeEditorView.k);
                animatorSet.addListener(new z(this));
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
            j6c.v1(themeEditorView.o, r6, r6, r6);
            if (wVar.getAdapter() == this.q1) {
                cm.w1(getCurrentFocus());
            }
            this.A1 = true;
            wVar.setVisibility(r6);
            frameLayout2.setVisibility(r6);
            this.o1.setVisibility(r6);
            wVar.setAlpha(0.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            Property property2 = View.ALPHA;
            float[] fArr = new float[1];
            fArr[r6] = 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c0Var, property2, fArr);
            float[] fArr2 = new float[1];
            fArr2[r6] = 0.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout3, property2, fArr2);
            float[] fArr3 = new float[1];
            fArr3[r6] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wVar, property2, fArr3);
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
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(v84Var, property2, fArr6);
            float[] fArr7 = new float[1];
            fArr7[c] = 1.0f;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(frameLayout2, property2, fArr7);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollOffsetY", this.z1);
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
            animatorSet2.addListener(new a0(this));
            animatorSet2.start();
            wVar.getAdapter().g(themeEditorView.f);
        }

        public final void B0() {
            int paddingTop;
            w wVar = this.l1;
            if (wVar.getChildCount() > 0 && wVar.getVisibility() == 0 && !this.A1) {
                int i = 0;
                View childAt = wVar.getChildAt(0);
                lm9 lm9Var = (lm9) wVar.J(childAt);
                if (wVar.getVisibility() == 0 && !this.A1) {
                    paddingTop = childAt.getTop() - cm.M(8.0f);
                } else {
                    paddingTop = wVar.getPaddingTop();
                }
                if (paddingTop > (-cm.M(1.0f)) && lm9Var != null && lm9Var.b() == 0) {
                    y0(false);
                    i = paddingTop;
                } else {
                    y0(true);
                }
                if (this.x1 != i) {
                    setScrollOffsetY(i);
                }
            }
        }

        @Override
        public final void C() {
            super.C();
            i0 i0Var = this.o1;
            if (i0Var.b.isFocused()) {
                cm.w1(i0Var.b);
            }
        }

        public int getScrollOffsetY() {
            return this.x1;
        }

        public void setScrollOffsetY(int i) {
            this.x1 = i;
            this.l1.setTopGlowOffset(i);
            this.m1.setTranslationY(this.x1);
            this.k1.setTranslationY(this.x1);
            this.n1.setTranslationY(this.x1);
            this.b.invalidate();
        }

        public final int x0() {
            w wVar = this.l1;
            if (wVar.getChildCount() != 0) {
                int i = 0;
                View childAt = wVar.getChildAt(0);
                lm9 lm9Var = (lm9) wVar.J(childAt);
                if (lm9Var != null) {
                    int paddingTop = wVar.getPaddingTop();
                    if (lm9Var.b() == 0 && childAt.getTop() >= 0) {
                        i = childAt.getTop();
                    }
                    return paddingTop - i;
                }
                return -1000;
            }
            return -1000;
        }

        public final void y0(boolean z) {
            Integer num;
            float f;
            View[] viewArr = this.u1;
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
            AnimatorSet[] animatorSetArr = this.v1;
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
            animatorSetArr[0].addListener(new y(this, z));
            animatorSetArr[0].start();
        }

        @Override
        public final boolean z() {
            return false;
        }
    }

    public static int b(float f, int i, int i2, boolean z) {
        int i3;
        int round;
        if (z) {
            i3 = cm.q.x;
        } else {
            i3 = cm.q.y - i2;
            i2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        }
        int i4 = i3 - i2;
        if (i == 0) {
            round = cm.M(10.0f);
        } else if (i == 1) {
            round = i4 - cm.M(10.0f);
        } else {
            round = Math.round((i4 - cm.M(20.0f)) * f) + cm.M(10.0f);
        }
        if (!z) {
            return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + round;
        }
        return round;
    }

    public final void a() {
        t tVar;
        this.m.getClass();
        if (this.d != null && (tVar = this.c) != null) {
            try {
                this.j.removeViewImmediate(tVar);
                this.c = null;
            } catch (Exception e) {
                pj4.g(e, false);
            }
            try {
                EditorAlert editorAlert = this.n;
                if (editorAlert != null) {
                    editorAlert.dismiss();
                    this.n = null;
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            this.d = null;
            p = null;
        }
    }

    public final void c() {
        if (!this.a) {
            this.a = true;
            cm.f3(this.b);
        }
    }

    public final void d(Activity activity, i6c i6cVar) {
        if (p != null) {
            p.a();
        }
        this.o = i6cVar;
        this.c = new t(this, activity);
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
            cm.v3(this.j, this.c, layoutParams2);
            this.j.addView(this.c, this.i);
            this.m = new pp2(activity, (WallpapersListActivity) null, new u(this));
            p = this;
            this.d = activity;
            e();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void e() {
        this.c.setBackgroundResource(2131232817);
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
