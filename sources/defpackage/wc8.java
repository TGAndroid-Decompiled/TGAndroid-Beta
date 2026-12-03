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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class wc8 extends e implements as7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final cw1 I;
    public byte J;
    public boolean K;
    public m8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public a8[] N;
    public FrameLayout O;
    public ow3 P;
    public b66 Q;
    public ImageView R;
    public uc8 S;
    public tb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public vc8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final rp e;
    public final gx4 f;
    public boolean h;
    public byte n;
    public mc9 r;
    public q30 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    public wc8(int i, boolean z, boolean z2, cw1 cw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new rp((byte) 4);
        this.f = new gx4(new WeakReference(this), new rt7((byte) 28));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = cw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void Z(cs6 cs6Var) {
        if (cs6Var != null) {
            ke8 ke8Var = new ke8(0, cs6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            ke8Var.d = text;
            ow3 ow3Var = ke8Var.e0;
            if (ow3Var != null) {
                ow3Var.setText(text);
            }
            ke8Var.t0 = new ap3(this, (byte) 22);
            ke8Var.k0(this.J, this.K);
            presentFragment(ke8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b = this.E;
        boolean z2 = this.H;
        if (z) {
            se8 se8Var = new se8(hashMap, arrayList, b, z2, this.I);
            Editable text2 = this.P.getText();
            this.a = text2;
            ke8 ke8Var2 = se8Var.a;
            if (ke8Var2 != null) {
                ke8Var2.d = text2;
                ow3 ow3Var2 = ke8Var2.e0;
                if (ow3Var2 != null) {
                    ow3Var2.setText(text2);
                }
            }
            tc8 tc8Var = new tc8(this, hashMap, arrayList, (byte) 1);
            ke8Var2.t0 = tc8Var;
            ke8 ke8Var3 = se8Var.b;
            ke8Var3.t0 = tc8Var;
            ke8Var2.u0 = new oz3(se8Var, (byte) 27);
            ke8Var3.u0 = new do4(se8Var, (byte) 26);
            byte b2 = this.J;
            boolean z3 = this.K;
            ke8Var2.k0(b2, z3);
            ke8Var3.k0(b2, z3);
            presentFragment(se8Var);
            return;
        }
        ke8 ke8Var4 = new ke8(0, cs6Var, hashMap, arrayList, b, z2, this.I, false);
        Editable text3 = this.P.getText();
        this.a = text3;
        ke8Var4.d = text3;
        ow3 ow3Var3 = ke8Var4.e0;
        if (ow3Var3 != null) {
            ow3Var3.setText(text3);
        }
        ke8Var4.t0 = new tc8(this, hashMap, arrayList, (byte) 0);
        ke8Var4.k0(this.J, this.K);
        presentFragment(ke8Var4);
    }

    public final void a0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (!hashMap.isEmpty() && this.Y != null && !this.y) {
            this.y = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                String str = null;
                if (obj instanceof ms6) {
                    ms6 ms6Var = (ms6) obj;
                    String str2 = ms6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ms6Var.I;
                    }
                    obj2.e = ms6Var.c;
                    obj2.f = ms6Var.g;
                    obj2.k = ms6Var.s;
                    obj2.o = ms6Var.b;
                    CharSequence charSequence = ms6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ms6Var.n;
                    obj2.j = ms6Var.r;
                    obj2.h = ms6Var.x;
                } else if (obj instanceof qs6) {
                    qs6 qs6Var = (qs6) obj;
                    String str3 = qs6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = qs6Var;
                    }
                    obj2.e = qs6Var.c;
                    obj2.f = qs6Var.g;
                    obj2.k = qs6Var.s;
                    CharSequence charSequence2 = qs6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = qs6Var.n;
                    obj2.j = qs6Var.r;
                    obj2.h = qs6Var.x;
                    TLRPC.BotInlineResult botInlineResult = qs6Var.N;
                    if (botInlineResult != null && qs6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = qs6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            this.Y.d(arrayList2);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.da));
    }

    public final void b0(boolean z) {
        boolean z2;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        if (this.O.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        FrameLayout frameLayout = this.O;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        frameLayout.setTag(num);
        if (this.P.getEditText().isFocused()) {
            pl.v1(this.P.getEditText());
        }
        this.P.m(true);
        FrameLayout frameLayout2 = this.O;
        if (z) {
            frameLayout2.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout2.setVisibility(4);
            this.Q.setVisibility(4);
        }
        b66 b66Var = this.Q;
        float f5 = 0.2f;
        float f6 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.2f;
        }
        b66Var.setScaleX(f);
        b66 b66Var2 = this.Q;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.2f;
        }
        b66Var2.setScaleY(f2);
        b66 b66Var3 = this.Q;
        float f7 = 0.0f;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        b66Var3.setAlpha(f3);
        tb tbVar = this.T;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.2f;
        }
        tbVar.setScaleX(f4);
        tb tbVar2 = this.T;
        if (z) {
            f5 = 1.0f;
        }
        tbVar2.setScaleY(f5);
        tb tbVar3 = this.T;
        if (!z) {
            f6 = 0.0f;
        }
        tbVar3.setAlpha(f6);
        FrameLayout frameLayout3 = this.O;
        if (z) {
            M = 0.0f;
        } else {
            M = pl.M(48.0f);
        }
        frameLayout3.setTranslationY(M);
        View view = this.U;
        if (!z) {
            f7 = pl.M(48.0f);
        }
        view.setTranslationY(f7);
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = wtb.h5;
        uub.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = wtb.j5;
        uub.l(aVar2, 5, i2, null);
        uub.l(this.actionBar, 1, i2, null);
        uub.l(this.actionBar, 3, wtb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 18));
        r6 w = this.actionBar.w();
        if (this.F) {
            w.a(2, 2131232506).setContentDescription(qf6.M0(2131745548, null));
        }
        r7 a = w.a(0, 2131231250);
        a.setContentDescription(qf6.M0(2131754834, null));
        a.e(1, 2131232273, qf6.M0(2131747510, null));
        uc8 uc8Var = new uc8(this, context);
        this.S = uc8Var;
        uub.h(i, null, uc8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(qf6.M0(2131750437, null));
        mc9 mc9Var = new mc9(context, null);
        this.r = mc9Var;
        mc9Var.setPadding(pl.M(6.0f), pl.M(4.0f), pl.M(6.0f), pl.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new w86(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, sye.e(-1, -1, 51));
        mc9 mc9Var2 = this.r;
        q30 q30Var = new q30(this, context, (byte) 10);
        this.s = q30Var;
        mc9Var2.setAdapter(q30Var);
        uub.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(qf6.M0(2131747898, null));
        this.S.addView(this.x, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new e12((byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, sye.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(2131231244);
        this.U.setTranslationY(pl.M(48.0f));
        this.S.addView(this.U, sye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        uub.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(pl.M(48.0f));
        this.S.addView(this.O, sye.e(-1, 48, 83));
        this.O.setOnTouchListener(new e12((byte) 19));
        ow3 ow3Var = this.P;
        if (ow3Var != null) {
            ow3Var.q();
        }
        this.P = new ow3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ah7.s1(ygc.t0).H0())});
        this.P.setHint(qf6.M0(2131754447, null));
        aw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        b66 b66Var = new b66((byte) 7, context, this);
        this.Q = b66Var;
        b66Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, sye.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(wtb.h0(pl.M(56.0f), wtb.w0(null, wtb.S5, false), wtb.w0(null, wtb.T5, false)));
        this.R.setImageResource(2131230879);
        this.R.setImportantForAccessibility(2);
        uub.s(this.R, wtb.U5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new gj((byte) 8));
        this.Q.addView(this.R, sye.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new ov7(this, (byte) 10));
        this.R.setOnLongClickListener(new mt(this, (byte) 8));
        TextPaint textPaint = this.V;
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        tb tbVar = new tb((byte) 25, context, this);
        this.T = tbVar;
        tbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, sye.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.E != 0) {
            this.P.setVisibility(8);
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
        if (i == es7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.X9));
        return arrayList;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ow3 ow3Var = this.P;
        if (ow3Var != null && ow3Var.e) {
            if (z) {
                ow3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        mc9 mc9Var = this.r;
        if (mc9Var != null) {
            mc9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        jx4 a = jx4.a();
        ArrayList arrayList2 = a.c;
        gx4 gx4Var = this.f;
        if (!arrayList2.contains(gx4Var)) {
            arrayList2.add(gx4Var);
        }
        fx4 fx4Var = a.d;
        boolean z = false;
        sc8 sc8Var = new sc8(this, (byte) 0);
        rp rpVar = this.e;
        rpVar.q(fx4Var, sc8Var);
        if (((fx4) rpVar.b) != null) {
            byte b = this.E;
            if (b != 1 && b != 2 && b != 10 && this.F) {
                arrayList = (ArrayList) rpVar.d;
            } else {
                arrayList = (ArrayList) rpVar.e;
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
        es7.f(this.currentAccount).b(this, es7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ow3 ow3Var = this.P;
        if (ow3Var != null) {
            ow3Var.q();
        }
        jx4.a().c(this.f);
        es7.f(this.currentAccount).n(this, es7.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.s;
        if (q30Var != null) {
            q30Var.f();
        }
        ow3 ow3Var = this.P;
        if (ow3Var != null) {
            ow3Var.v();
        }
        mc9 mc9Var = this.r;
        if (mc9Var != null) {
            mc9Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 8));
        }
    }
}
