package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class wh8 extends e implements ax7 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final yv1 L;
    public byte M;
    public boolean N;
    public m8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public a8[] Q;
    public FrameLayout R;
    public ay3 S;
    public tx5 T;
    public ImageView U;
    public uh8 V;
    public ub W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public vh8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final qq e;
    public final pz4 f;
    public boolean h;
    public byte n;
    public ch9 r;
    public n82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public wh8(int i, boolean z, boolean z2, yv1 yv1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new qq((byte) 5);
        this.f = new pz4(new WeakReference(this), new s98((byte) 8));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = yv1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X9));
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = yle.b5;
        ane.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = yle.d5;
        ane.l(aVar2, 5, i2, null);
        ane.l(this.actionBar, 1, i2, null);
        ane.l(this.actionBar, 3, yle.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 21));
        r6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, 2131232517).setContentDescription(fj6.M0(2131745365, null));
        }
        r7 a = y.a(0, 2131231253);
        a.setContentDescription(fj6.M0(2131754834, null));
        a.e(1, 2131232280, fj6.M0(2131747328, null));
        uh8 uh8Var = new uh8(this, context);
        this.V = uh8Var;
        ane.h(i, null, uh8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(fj6.M0(2131750364, null));
        ch9 ch9Var = new ch9(context, null);
        this.r = ch9Var;
        ch9Var.setPadding(nm.M(6.0f), nm.M(4.0f), nm.M(6.0f), nm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new xb6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, euh.e(-1, -1, 51));
        ch9 ch9Var2 = this.r;
        n82 n82Var = new n82(this, context, (byte) 14);
        this.s = n82Var;
        ch9Var2.setAdapter(n82Var);
        ane.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(fj6.M0(2131747716, null));
        this.V.addView(this.x, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new r52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, euh.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(2131231247);
        this.X.setTranslationY(nm.M(48.0f));
        this.V.addView(this.X, euh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        ane.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(nm.M(48.0f));
        this.V.addView(this.R, euh.e(-1, 48, 83));
        this.R.setOnTouchListener(new r52((byte) 15));
        ay3 ay3Var = this.S;
        if (ay3Var != null) {
            ay3Var.q();
        }
        this.S = new ay3(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(mk7.w1(t9f.w0).J0())});
        this.S.setHint(fj6.M0(2131754447, null));
        ox3 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        tx5 tx5Var = new tx5((byte) 10, context, this);
        this.T = tx5Var;
        tx5Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, euh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(yle.g0(nm.M(56.0f), yle.v0(null, yle.M5, false), yle.v0(null, yle.N5, false)));
        this.U.setImageResource(2131230880);
        this.U.setImportantForAccessibility(2);
        ane.s(this.U, yle.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new hk((byte) 7));
        this.T.addView(this.U, euh.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new cr6(this, (byte) 17));
        this.U.setOnLongClickListener(new ku(this, (byte) 9));
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setTypeface(nm.o());
        ub ubVar = new ub((byte) 26, context, this);
        this.W = ubVar;
        ubVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, euh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.H != 0) {
            this.S.setVisibility(8);
        }
        if (this.h && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.w.setVisibility(0);
            this.r.setEmptyView(null);
        } else {
            this.w.setVisibility(8);
            this.r.setEmptyView(this.x);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.R9));
        return arrayList;
    }

    public final void h0(rv6 rv6Var) {
        if (rv6Var != null) {
            kj8 kj8Var = new kj8(0, rv6Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            kj8Var.d = text;
            ay3 ay3Var = kj8Var.h0;
            if (ay3Var != null) {
                ay3Var.setText(text);
            }
            kj8Var.w0 = new cf3(this, (byte) 29);
            kj8Var.s0(this.M, this.N);
            presentFragment(kj8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (z) {
            sj8 sj8Var = new sj8(hashMap, arrayList, b, z2, this.L);
            Editable text2 = this.S.getText();
            this.a = text2;
            kj8 kj8Var2 = sj8Var.a;
            if (kj8Var2 != null) {
                kj8Var2.d = text2;
                ay3 ay3Var2 = kj8Var2.h0;
                if (ay3Var2 != null) {
                    ay3Var2.setText(text2);
                }
            }
            th8 th8Var = new th8(this, hashMap, arrayList, (byte) 1);
            kj8Var2.w0 = th8Var;
            kj8 kj8Var3 = sj8Var.b;
            kj8Var3.w0 = th8Var;
            kj8Var2.x0 = new xa8(sj8Var, (byte) 4);
            kj8Var3.x0 = new nk4(sj8Var);
            byte b2 = this.M;
            boolean z3 = this.N;
            kj8Var2.s0(b2, z3);
            kj8Var3.s0(b2, z3);
            presentFragment(sj8Var);
            return;
        }
        kj8 kj8Var4 = new kj8(0, rv6Var, hashMap, arrayList, b, z2, this.L, false);
        Editable text3 = this.S.getText();
        this.a = text3;
        kj8Var4.d = text3;
        ay3 ay3Var3 = kj8Var4.h0;
        if (ay3Var3 != null) {
            ay3Var3.setText(text3);
        }
        kj8Var4.w0 = new th8(this, hashMap, arrayList, (byte) 0);
        kj8Var4.s0(this.M, this.N);
        presentFragment(kj8Var4);
    }

    public final void i0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.b0 != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str2 = bw6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = bw6Var.I;
                    }
                    obj2.e = bw6Var.c;
                    obj2.f = bw6Var.g;
                    obj2.k = bw6Var.s;
                    obj2.o = bw6Var.b;
                    CharSequence charSequence = bw6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = bw6Var.n;
                    obj2.j = bw6Var.r;
                    obj2.h = bw6Var.x;
                } else if (obj instanceof fw6) {
                    fw6 fw6Var = (fw6) obj;
                    String str3 = fw6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = fw6Var;
                    }
                    obj2.e = fw6Var.c;
                    obj2.f = fw6Var.g;
                    obj2.k = fw6Var.s;
                    CharSequence charSequence2 = fw6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = fw6Var.n;
                    obj2.j = fw6Var.r;
                    obj2.h = fw6Var.x;
                    ntb ntbVar = fw6Var.N;
                    if (ntbVar != null && fw6Var.H) {
                        obj2.m = ntbVar;
                        obj2.n = fw6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.b0.m(arrayList2);
        }
    }

    public final void j0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        if (this.R.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        FrameLayout frameLayout = this.R;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        frameLayout.setTag(num);
        if (this.S.getEditText().isFocused()) {
            nm.x1(this.S.getEditText());
        }
        this.S.m(true);
        FrameLayout frameLayout2 = this.R;
        if (z) {
            frameLayout2.setVisibility(0);
            this.T.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.T.setVisibility(4);
        }
        tx5 tx5Var = this.T;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        tx5Var.setScaleX(f);
        tx5 tx5Var2 = this.T;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        tx5Var2.setScaleY(f2);
        tx5 tx5Var3 = this.T;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        tx5Var3.setAlpha(f3);
        ub ubVar = this.W;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        ubVar.setScaleX(f4);
        ub ubVar2 = this.W;
        if (z) {
            f5 = 1.0f;
        }
        ubVar2.setScaleY(f5);
        ub ubVar3 = this.W;
        if (!z) {
            f6 = 0.0f;
        }
        ubVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.R;
        if (z) {
            M = 0.0f;
        } else {
            M = nm.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.X;
        if (!z) {
            f7 = nm.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ay3 ay3Var = this.S;
        if (ay3Var != null && ay3Var.e) {
            if (z) {
                ay3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ch9 ch9Var = this.r;
        if (ch9Var != null) {
            ch9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 7));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        sz4 a = sz4.a();
        ArrayList arrayList2 = a.c;
        pz4 pz4Var = this.f;
        if (!arrayList2.contains(pz4Var)) {
            arrayList2.add(pz4Var);
        }
        oz4 oz4Var = a.d;
        boolean z = false;
        sh8 sh8Var = new sh8(this, (byte) 0);
        qq qqVar = this.e;
        qqVar.s(oz4Var, sh8Var);
        if (((oz4) qqVar.b) != null) {
            byte b = this.H;
            if (b != 1 && b != 2 && b != 10 && this.I) {
                arrayList = (ArrayList) qqVar.d;
            } else {
                arrayList = (ArrayList) qqVar.e;
            }
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        if (arrayList == null) {
            z = true;
        }
        this.h = z;
        a.b(this.classGuid);
        ex7.f(this.currentAccount).b(this, ex7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ay3 ay3Var = this.S;
        if (ay3Var != null) {
            ay3Var.q();
        }
        sz4.a().c(this.f);
        ex7.f(this.currentAccount).n(this, ex7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.s;
        if (n82Var != null) {
            n82Var.f();
        }
        ay3 ay3Var = this.S;
        if (ay3Var != null) {
            ay3Var.v();
        }
        ch9 ch9Var = this.r;
        if (ch9Var != null) {
            ch9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 7));
        }
    }
}
