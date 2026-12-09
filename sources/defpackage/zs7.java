package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zs7 extends e implements bp6, zu7, pad {
    public static final pd4 F0 = new pd4(null, 0, null);
    public final HashMap A0;
    public final int[] B0;
    public wb C0;
    public final hl4[] D0;
    public ol3 E;
    public sm0 E0;
    public float F;
    public ValueAnimator G;
    public int H;
    public mz8 I;
    public l61 J;
    public Boolean K;
    public ps7 L;
    public eua M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public zr7 S;
    public dua T;
    public boolean U;
    public final ws7 V;
    public final HashMap W;
    public final HashMap X;
    public final rs7[] Y;
    public final nd4[] Z;
    public s45 a;
    public final zr7 a0;
    public final vs7[] b;
    public final xd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public int f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public byte i0;
    public final HashSet j0;
    public final HashSet k0;
    public int l0;
    public boolean m0;
    public boolean n;
    public HashSet n0;
    public final fu7 o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final HashSet r0;
    public boolean s;
    public final bt7[] s0;
    public ia9 t0;
    public ia9 u0;
    public int v0;
    public int w;
    public boolean w0;
    public ts1 x;
    public boolean x0;
    public ns7 y;
    public int y0;
    public yl5 z0;

    public zs7() {
        super(null);
        float f;
        this.b = new vs7[]{new vs7(), new vs7(), new vs7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = bna.R0;
        this.R = "";
        boolean z = xi7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new ws7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new rs7[3];
        this.Z = new nd4[3];
        this.a0 = new zr7(this, (byte) 9);
        this.b0 = new xd4(new hu3((byte) 23), new id4(od4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.j0 = new HashSet();
        this.k0 = new HashSet();
        this.l0 = 1;
        this.o0 = new fu7(this.currentAccount, new as7(this, (byte) 6));
        this.r0 = new HashSet();
        this.s0 = new bt7[2];
        this.v0 = -1;
        this.y0 = -1;
        this.A0 = new HashMap();
        this.B0 = new int[]{-1, -1, -1};
        this.D0 = new hl4[2];
    }

    public static TLRPC.Message A1(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.Message message = (TLRPC.Message) obj;
                if (message != null && !TextUtils.isEmpty(message.message)) {
                    return message;
                }
            }
            return (TLRPC.Message) arrayList.get(0);
        }
        return null;
    }

    public static String C1(int i, pa7 pa7Var) {
        return i + "_" + pa7.B0(pa7Var.k) + "_" + pa7Var.f1();
    }

    public static String G1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(pa7.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void I0(int i, hl4 hl4Var, hl7 hl7Var, ArrayList arrayList) {
        if (hl7Var != null) {
            ArrayList arrayList2 = hl7Var.c;
            ArrayList arrayList3 = hl7Var.b;
            if (!arrayList3.isEmpty()) {
                xi7.s1(i).k4(arrayList3, true);
            }
            if (!arrayList2.isEmpty()) {
                xi7.s1(i).d4(arrayList2, true);
            }
        }
        hl4Var.b = hl7Var;
        hl4Var.c = arrayList;
        hl4Var.a = true;
        yb5 yb5Var = (yb5) hl4Var.d;
        hl4Var.d = null;
        if (yb5Var != null) {
            yb5Var.run();
        }
    }

    public static boolean R0(vs7 vs7Var) {
        ArrayList arrayList = vs7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static boolean S0(vs7 vs7Var) {
        ArrayList arrayList = vs7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof pa7) {
                return true;
            }
        }
        return false;
    }

    public static float U0(View view, float f) {
        int height;
        if (view instanceof qc4) {
            qc4 qc4Var = (qc4) view;
            if (f < 0.0f) {
                f = qc4Var.getProgress();
            }
            height = bm.X1(Math.max(0.0f, Math.min(1.0f, f)), qc4Var.g0, qc4Var.h0);
        } else if (view instanceof zb4) {
            zb4 zb4Var = (zb4) view;
            if (f < 0.0f) {
                f = zb4Var.getProgress();
            }
            int i = zb4Var.S.p;
            int i2 = zb4Var.T.p;
            return (1.0f - zb4Var.g0) * bm.X1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static void X1(vs7 vs7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = vs7Var.a;
            HashSet hashSet = vs7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof pa7) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    pa7 pa7Var = (pa7) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) vs7Var.c.remove(pa7Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            pa7 pa7Var2 = (pa7) obj;
                            if (pa7Var2 != null && pa7Var2.k != null) {
                                hashSet.remove(pa7.B0(pa7Var2.k) + ":" + pa7Var2.k.id);
                            }
                        }
                    } else if (pa7Var.k != null) {
                        hashSet.remove(pa7.B0(pa7Var.k) + ":" + pa7Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static boolean Y0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 != null && (i = feedPosition.date) <= (i2 = feedPosition2.date)) {
            if (i != i2 || feedPosition.id <= feedPosition2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static iwb a0(zs7 zs7Var) {
        return zs7Var.resourceProvider;
    }

    public static iwb b0(zs7 zs7Var) {
        return zs7Var.resourceProvider;
    }

    public static void h0(dd4 dd4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = dd4Var.i;
        String l = fu7.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = fu7.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = ndc.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = fu7.i(((fdc) obj).a);
            if (!i4.isEmpty() && !i4.equals(l2) && !arrayList3.contains(i4)) {
                arrayList3.add(i4);
            }
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language)) {
            lowerCase = "en";
        } else {
            lowerCase = language.toLowerCase();
        }
        if (!lowerCase.equals(l2) && !arrayList3.contains(lowerCase)) {
            arrayList3.add(0, lowerCase);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            String str = (String) obj2;
            if (!arrayList2.contains(str)) {
                arrayList2.add(str);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!arrayList2.contains(str2)) {
                arrayList2.add(str2);
            }
        }
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            String A0 = dcc.A0(dcc.F0(str3, null, null, true));
            if (A0 == null) {
                A0 = str3;
            }
            arrayList.add(new bd4(A0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                dd4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131747931, null).concat(" ￼"));
        wo2 wo2Var = new wo2(2131232459, 2);
        wo2Var.c(bm.M(12.0f));
        spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new bd4(spannableStringBuilder, "more", null));
    }

    public static void k0(ViewGroup viewGroup, boolean z) {
        float f;
        o97 o97Var;
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        ViewPropertyAnimator animate = viewGroup.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t63.h);
        if (z) {
            o97Var = null;
        } else {
            o97Var = new o97(viewGroup, (byte) 15);
        }
        interpolator.withEndAction(o97Var).start();
    }

    public static void q0(vs7 vs7Var, List list, pd4 pd4Var) {
        HashMap hashMap = vs7Var.d;
        if (pd4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(G1(message))) {
                    hashMap.put(G1(message), pd4Var);
                }
            }
        }
    }

    public final qi2 A0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624318, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131745464, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        lxb.X(textView, nwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(kh6.M0(2131745471, null));
        textView2.setTextSize(14.0f);
        lxb.X(textView2, nwb.y6, getResourceProvider());
        textView2.setGravity(17);
        qi2 qi2Var = new qi2(context, textView, textView2, imageView);
        qi2Var.setOrientation(1);
        qi2Var.setGravity(17);
        qi2Var.setPadding(bm.M(24.0f), bm.M(12.0f), bm.M(24.0f), bm.M(12.0f));
        qi2Var.addView((View) imageView, k1f.t(130, 130, 1, 0, 0, 0, 16));
        qi2Var.addView(textView, k1f.o(-1, -2));
        qi2Var.addView(textView2, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return qi2Var;
    }

    @Override
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final us7 B0(Context context, int i) {
        vs7 vs7Var = this.b[i];
        us7 us7Var = new us7(this, context, i, new f(this, i, vs7Var, context, (byte) 7), new wf(this, i, vs7Var, (byte) 10), new qh(this, i, (byte) 16));
        us7Var.setClipToPadding(false);
        us7Var.setPadding(0, M0(), 0, N0(i));
        us7Var.j(new qs7(this, i, us7Var, vs7Var));
        this.glassEngine.b(us7Var);
        return us7Var;
    }

    public final void B1(int i) {
        us7 us7Var;
        int height;
        Iterator it;
        float size;
        at7 at7Var;
        int i2;
        at7 at7Var2;
        int indexOf;
        int i3;
        bt7 bt7Var;
        int i4;
        View view;
        Integer num;
        float f;
        bt7 g0 = g0(i);
        vs7 vs7Var = this.b[i];
        if (g0 != null) {
            ArrayList arrayList = g0.d;
            ArrayList arrayList2 = g0.c;
            if (!this.h) {
                us7 us7Var2 = vs7Var.g;
                HashMap hashMap = vs7Var.J;
                if (us7Var2 != null && vs7Var.t) {
                    if ((!vs7Var.s || !vs7Var.x) && !vs7Var.v && !X0() && (height = (us7Var = vs7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < us7Var.getChildCount(); i5++) {
                            View childAt = us7Var.getChildAt(i5);
                            if (childAt instanceof qc4) {
                                qc4 qc4Var = (qc4) childAt;
                                if (qc4Var.getMessage() != null) {
                                    String G1 = G1(qc4Var.getMessage().k);
                                    hashMap2.put(G1, childAt);
                                    hashMap.put(G1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = vs7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof pa7) {
                                arrayList3.add(G1(((pa7) obj).k));
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            int i7 = 1;
                            int i8 = -1;
                            for (int size3 = arrayList3.size() - 1; size3 >= 0 && i8 < 0; size3--) {
                                if (hashMap2.containsKey(arrayList3.get(size3))) {
                                    i8 = size3;
                                }
                            }
                            float f2 = 0.0f;
                            while (hashMap.values().iterator().hasNext()) {
                                f2 += ((Integer) it.next()).intValue();
                            }
                            if (hashMap.isEmpty()) {
                                size = height / 4.0f;
                            } else {
                                size = f2 / hashMap.size();
                            }
                            int i9 = 0;
                            while (true) {
                                at7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    at7Var2 = null;
                                } else {
                                    at7Var2 = (at7) k10.g(i7, arrayList);
                                }
                                if (at7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(at7Var2.i);
                                }
                                if (at7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = g0.f;
                                } else {
                                    i2 = i7;
                                    i3 = g0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (at7Var2 != null && vs7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    bt7Var = g0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && at7Var2 != null) {
                                        break;
                                    }
                                    if (view2 != null) {
                                        view = view2;
                                        num = Integer.valueOf(view2.getHeight());
                                    } else {
                                        view = view2;
                                        num = (Integer) hashMap.get(arrayList3.get(i11));
                                    }
                                    if (num != null) {
                                        f = num.intValue();
                                    } else {
                                        f = size;
                                    }
                                    f3 += f;
                                    if (i11 >= i10 && (at7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    g0 = bt7Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && at7Var2 == null && vs7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                at7 at7Var3 = (at7) arrayList2.remove(0);
                                at7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(at7Var3);
                                i7 = i2;
                                i9 = i7;
                                g0 = bt7Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                Y1(vs7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                at7Var = (at7) k10.g(i2, arrayList);
                            }
                            at7 at7Var4 = at7Var;
                            if (arrayList2.isEmpty()) {
                                if (at7Var4 == null || (arrayList3.indexOf(at7Var4.i) <= i8 && !vs7Var.u)) {
                                    I1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void C0(Context context, int i) {
        vs7 vs7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        xs7 xs7Var = new xs7(context);
        sm0 sm0Var = this.E0;
        if (sm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(nwb.d6));
            sm0 sm0Var2 = new sm0(s45Var, s45Var, s45Var);
            this.E0 = sm0Var2;
            sm0Var = sm0Var2;
        }
        qm0 c = sm0Var.c(xs7Var, new jm0(nwb.d6, this.resourceProvider), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        xs7Var.setBackground(c);
        xs7Var.setPadding(bm.M(11.0f), bm.M(11.0f), bm.M(11.0f), bm.M(11.0f));
        w7f.b(xs7Var, 0.02f, 1.2f);
        int i2 = nwb.Hi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = bm.M(19.0f);
        int themedColor2 = getThemedColor(nwb.Di);
        int r1 = nwb.r1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(nwb.i0(M, M, M, M, themedColor2, r1, r1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232456);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, k1f.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(kh6.M0(2131747966, null));
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 5, 0, 0, 0));
        xs7Var.addView(linearLayout, k1f.e(-2, -1, 17));
        xs7Var.setOnClickListener(new w0(this, i, (byte) 14));
        xs7Var.setVisibility(4);
        xs7Var.setAlpha(0.0f);
        frameLayout.addView(xs7Var, k1f.e(-2, -1, 17));
        vs7Var.j = frameLayout;
        vs7Var.k = xs7Var;
        vs7Var.l = linearLayout;
        vs7Var.m = imageView;
        vs7Var.n = textView;
        vs7Var.o = Boolean.FALSE;
    }

    public final void D0(String str) {
        int i;
        HashSet g = qt7.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            qt7.o(this.currentAccount, g);
            qt7.k(this.currentAccount, null);
        }
        p0();
        boolean[] zArr = new boolean[1];
        String F02 = dcc.F0(str, zArr, null, true);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        m41.b0(this).K(2131624105, dcc.z0(bm.V2(kh6.a0(null, null, i, F02))), kh6.M0(2131745159, null), new zr7(this, (byte) 14)).j();
    }

    public final void D1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.D1(int):void");
    }

    public final String E0(int i, pa7 pa7Var) {
        String j;
        if (i == 0 && pa7Var != null && fu7.f(this.currentAccount)) {
            TLRPC.Message message = pa7Var.k;
            fu7 fu7Var = this.o0;
            if (fu7Var.k(message) != 0 && (j = fu7Var.j(pa7Var.k)) != null && !"?".equals(j) && dcc.F0(j, null, null, false) != null) {
                return j;
            }
        }
        return null;
    }

    public final void E1(kw1 kw1Var, int i, pa7 pa7Var) {
        rd4 F02 = F0(i, pa7Var, "open_post", null);
        pd4 pd4Var = F02.f;
        if (pd4Var != null) {
            kw1Var.Hb = new c01(pd4Var, new int[]{F02.d}, pa7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        kw1Var.Ib = F02;
    }

    public final rd4 F0(int i, pa7 pa7Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-pa7.B0(pa7Var.k)));
        long B0 = pa7.B0(pa7Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        vs7[] vs7VarArr = this.b;
        Integer num = (Integer) vs7VarArr[i].e.get(G1(pa7Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = pa7Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new rd4(B0, j, f1, str, str2, str3, (pd4) vs7VarArr[i].d.get(G1(pa7Var.k)), od4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final c8 F1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new ix5(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final LinearLayout G0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(bm.M(220.0f));
        linearLayout.setMinimumHeight(bm.M(64.0f));
        int themedColor = getThemedColor(nwb.F8);
        int themedColor2 = getThemedColor(nwb.E8);
        int themedColor3 = getThemedColor(nwb.I5);
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            if (z) {
                i2 = 2131232332;
            } else {
                i2 = 2131232331;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, k1f.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747971;
            } else {
                i3 = 2131747964;
            }
            textView.setText(kh6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, k1f.t(-2, -2, 1, 0, 3, 0, 0));
            float M = bm.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new oy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, k1f.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    @Override
    public final void H() {
        w0();
        ts1 ts1Var = this.x;
        if (ts1Var != null) {
            v1(ts1Var.getCurrentPosition());
        }
    }

    public final int H0(int i) {
        vs7 vs7Var = this.b[i];
        us7 us7Var = vs7Var.g;
        int i2 = -1;
        if (us7Var != null && us7Var.getChildCount() != 0) {
            int round = Math.round(O0(i));
            for (int i3 = 0; i3 < vs7Var.g.getChildCount(); i3++) {
                View childAt = vs7Var.g.getChildAt(i3);
                vs7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > bm.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void H1(rd4 rd4Var) {
        this.b0.b();
        String i = od4.i(this.currentAccount);
        if (i != null) {
            od4.e.postRunnable(new hd4(i, rd4Var, (byte) 0));
        }
    }

    public final void I1(int i) {
        bt7 g0 = g0(i);
        if (g0 != null && !this.h) {
            int i2 = this.classGuid;
            yr7 yr7Var = new yr7(this, i, (byte) 1);
            if (!g0.g && !g0.h && g0.c.isEmpty()) {
                g0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = g0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(g0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new tc((byte) 0), new lg7(g0, yr7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void J0() {
        boolean z;
        if (xi7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false)) {
            return;
        }
        xi7.s1(this.currentAccount).a4.edit().putBoolean("news_pinch_done", true).apply();
        this.w0 = true;
        if (this.V.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.x0 = z;
        vs7[] vs7VarArr = this.b;
        Y1(vs7VarArr[0]);
        Y1(vs7VarArr[1]);
    }

    public final void J1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        vs7 vs7Var = this.b[i];
        ml7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = vs7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof pa7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                pa7 pa7Var = (pa7) obj;
                ArrayList arrayList3 = (ArrayList) vs7Var.c.get(pa7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        pa7 pa7Var2 = (pa7) obj2;
                        if (pa7Var2 != null && (message = pa7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = pa7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = vs7Var.G;
        TL_feed.FeedPosition feedPosition2 = vs7Var.H;
        messagesStorage.getClass();
        messagesStorage.a.b(new md7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final int K0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.K0():int");
    }

    public final void K1(int i) {
        vs7 vs7Var;
        us7 us7Var;
        if (i >= 0) {
            vs7[] vs7VarArr = this.b;
            if (i < vs7VarArr.length && (us7Var = (vs7Var = vs7VarArr[i]).g) != null) {
                if (us7Var.g3.K0() < 2) {
                    vs7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                z17 z17Var = vs7Var.h;
                if (z17Var == null) {
                    us7 us7Var2 = vs7Var.g;
                    z17Var = new z17(us7Var2, us7Var2.g3);
                    vs7Var.h = z17Var;
                    z17Var.n = new wr7(this);
                    z17Var.r = new ny3(this, (byte) 1);
                }
                z17Var.o(1);
                vs7Var.h.n(0, 0, false, false);
            }
        }
    }

    public final void L0(int i, pa7 pa7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-pa7.B0(pa7Var.k)));
        if (TextUtils.isEmpty(we2.K(M0, false))) {
            sb = null;
        } else {
            String K = we2.K(getMessagesController().M0(Long.valueOf(-pa7.B0(pa7Var.k))), false);
            String k = k10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = js8.p(k, K, "/");
                p.append(pa7Var.f1());
                sb = p.toString();
            } else {
                StringBuilder l = k10.l(k, "c/");
                l.append(-pa7.B0(pa7Var.k));
                l.append("/");
                l.append(pa7Var.f1());
                sb = l.toString();
            }
        }
        nma nmaVar = new nma(getParentActivity(), arrayList, null, we2.V(M0), sb, false, this.resourceProvider);
        nmaVar.j2 = new jq(this, i, pa7Var, (byte) 10);
        showDialog(nmaVar);
    }

    public final void L1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            vs7[] vs7VarArr = this.b;
            vs7 vs7Var = vs7VarArr[2];
            zr7 zr7Var = this.S;
            if (zr7Var != null) {
                bm.r(zr7Var);
            }
            this.S = null;
            vs7Var.a.clear();
            vs7Var.b.clear();
            vs7Var.c.clear();
            vs7Var.d.clear();
            t0(2);
            vs7Var.e.clear();
            vs7Var.p = null;
            vs7Var.t = false;
            vs7Var.v = false;
            vs7Var.u = false;
            vs7Var.w = false;
            Y1(vs7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                us7 us7Var = vs7VarArr[2].g;
                k0(this.x, !z);
                k0(us7Var, z);
                if (z) {
                    us7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new cs7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            zr7 zr7Var2 = new zr7(this, (byte) 1);
            this.S = zr7Var2;
            bm.g3(zr7Var2, 500L);
        }
    }

    public final int M0() {
        int i;
        xta xtaVar = this.simpleActionBar;
        if (xtaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (xtaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final float M1(int i) {
        us7 us7Var;
        View m;
        int M = bm.M(48.0f);
        if (i < 0 || i >= 2 || (us7Var = this.b[i].g) == null || us7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (us7Var.g3.K0() > 0 || (m = us7Var.g3.m(0)) == null || (us7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, us7Var.getPaddingTop() - m.getY()));
    }

    public final int N0(int i) {
        int i2;
        int i3 = this.H;
        if (K0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = bm.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final void N1(int i, pa7 pa7Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        H1(F0(i, pa7Var, str, null));
        if (z) {
            lu2.u(null, 2131747970, m41.b0(this), 2131624110, 36);
            return;
        }
        qt7.m(this.currentAccount, -pa7.B0(pa7Var.k), new as7(this, (byte) 4), true);
        vs7 vs7Var = this.b[i];
        if (vs7Var.a.remove(pa7Var)) {
            vs7Var.c.remove(pa7Var);
            Y1(vs7Var);
        }
        lu2.u(null, 2131747963, m41.b0(this), 2131624109, 36);
    }

    public final float O0(int i) {
        float M1 = M1(i);
        int M0 = M0() - bm.M(9.0f);
        return Math.max(M0(), ((bm.M(48.0f) + M0) - bm.M(4.0f)) - M1);
    }

    public final void O1(boolean z, boolean z2) {
        vs7[] vs7VarArr;
        float f;
        if (this.U != z) {
            this.U = z;
            Arrays.fill(this.B0, -1);
            a2(true);
            xi7.e1().edit().putBoolean("news_expanded", z).apply();
            Q0();
            int i = 0;
            while (true) {
                vs7VarArr = this.b;
                if (i >= vs7VarArr.length) {
                    break;
                }
                rs7[] rs7VarArr = this.Y;
                if (!z2) {
                    rs7VarArr[i] = u0(i);
                } else {
                    rs7 rs7Var = rs7VarArr[i];
                    if (rs7Var != null) {
                        rs7Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (ws7 ws7Var : this.W.values()) {
                ws7Var.a(f);
            }
            this.V.a(f);
            if (!xi7.s1(this.currentAccount).a4.getBoolean("news_pinch_done", false) && !this.w0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    Y1(vs7VarArr[i2]);
                }
            }
        }
    }

    public final int P0() {
        int i;
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null && xtaVar.getOccupyStatusBar()) {
            i = bm.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - bm.M(48.0f)) / 2) + i;
    }

    public final void P1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof cp6) {
                    ((cp6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        Z1(false);
    }

    public final void Q0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void Q1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            L1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new cs7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(t63.h);
        this.G.start();
        b2(0, true);
        b2(1, true);
        Z1(true);
    }

    public final void R1(zb4 zb4Var) {
        boolean z;
        final at7 ad = zb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final wz5 L = wz5.L(this, zb4Var);
                wz5 M = L.M();
                c8 c8Var = null;
                M.b(2131232067, kh6.M0(2131753741, null), new zo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = v11.x(parse, null, null, v11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232214, str2, new Runnable(this) {
                        public final zs7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            at7 at7Var = ad;
                            wz5 wz5Var = L;
                            zs7 zs7Var = this.b;
                            switch (b) {
                                case 0:
                                    wz5Var.v();
                                    zs7Var.z1(at7Var);
                                    return;
                                default:
                                    zs7Var.m1(wz5Var, at7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        an textView = c8Var2.getTextView();
                        textView.setMaxWidth(bm.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232098, str3, new js7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232195, str4, new js7(this, ad, (byte) 1), false);
                }
                L.b(2131232098, kh6.M0(2131744838, null), new k20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232113, kh6.M0(2131751725, null), new js7(this, ad, (byte) 2), false);
                int i = 4;
                L.b(2131232195, kh6.M0(2131754939, null), new zr7(this, (byte) 4), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232078, kh6.M0(2131745894, null), new Runnable(this) {
                        public final zs7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            at7 at7Var = ad;
                            wz5 wz5Var = L;
                            zs7 zs7Var = this.b;
                            switch (b) {
                                case 0:
                                    wz5Var.v();
                                    zs7Var.z1(at7Var);
                                    return;
                                default:
                                    zs7Var.m1(wz5Var, at7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.I;
                if (linearLayout != null) {
                    c8 c8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof c8) {
                            if (c8Var == null) {
                                c8Var = (c8) linearLayout.getChildAt(i2);
                            }
                            c8Var3 = (c8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (c8Var != null) {
                        if (c8Var == c8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c8Var.n(12, true, z);
                    }
                    if (c8Var3 != null && c8Var3 != c8Var) {
                        c8Var3.n(12, false, true);
                    }
                }
                int M2 = bm.M(48.0f);
                if (!tL_sponsoredMessage.can_report) {
                    i = 3;
                }
                int M3 = bm.M(16.0f) + bm.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int M0 = M0() + iArr[1];
                int M4 = bm.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = zb4Var.getWidth();
                float f = width;
                float w = j07.w((((this.fragmentView.getRootView().getHeight() - M0) - M4) - M3) - bm.M(16.0f), zb4Var.getHeight(), (width - bm.M(16.0f)) / f, 0.3f);
                float M5 = bm.M(22.0f) / w;
                Q0();
                L.Z(new ss7(M5, w, getThemedColor(nwb.d6)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = w;
                L.a0 = true;
                L.W = M0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S1() {
        xta xtaVar;
        View backButton;
        int i;
        us7 us7Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (xtaVar = this.simpleActionBar) != null && (backButton = xtaVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            yl5 yl5Var = this.z0;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = new yl5(getParentActivity(), 1);
            yl5Var2.q(true);
            yl5Var2.d = 3500L;
            yl5Var2.U = true;
            yl5Var2.e = true;
            yl5Var2.r(12.0f);
            yl5Var2.n(11.0f, 7.15f, 11.0f, 6.85f);
            yl5Var2.v(14.0f);
            yl5Var2.g1 = bm.O(16.0f);
            yl5Var2.E = bm.O(7.0f);
            yl5Var2.F = bm.O(6.0f);
            yl5Var2.h1 = bm.O(2.5f);
            yl5Var2.i1 = bm.O(4.0f);
            this.z0 = yl5Var2;
            yl5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, bm.M(8.0f), 0);
            ts1 ts1Var = this.x;
            if (ts1Var != null) {
                i = ts1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            vs7 vs7Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (us7Var = vs7Var.g) != null) {
                yl5Var2.V0 = us7Var;
                yl5Var2.invalidate();
            } else {
                yl5Var2.l(getBaseSimpleGlass().c);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131747948, null));
            spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) kh6.M0(2131747947, null));
            yl5Var2.u(spannableStringBuilder);
            yl5Var2.r0 = new sk7(this, yl5Var2, (byte) 9);
            ((FrameLayout) this.fragmentView).addView(yl5Var2, k1f.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            yl5Var2.p(0.0f, scaleX - yl5Var2.getPaddingLeft());
            yl5Var2.setTranslationY((height - bm.O(1.67f)) + bm.M(4.0f));
            yl5Var2.w();
        }
    }

    public final wm0 T0(boolean z) {
        float f;
        float f2;
        wm0 wm0Var = new wm0(this.resourceProvider);
        wm0Var.e = new w47((byte) 29);
        wm0Var.d(285212672, 117440511);
        wm0Var.c(536870912, 301989887);
        wm0Var.b(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = bm.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = bm.O(f2);
        wm0Var.n = O;
        wm0Var.r = O2;
        float O3 = bm.O(0.4f);
        float O4 = bm.O(0.4f);
        wm0Var.f = O3;
        wm0Var.h = O4;
        return wm0Var;
    }

    public final int T1() {
        byte b = this.i0;
        if (b != 0) {
            return b;
        }
        if (!xi7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false) && qt7.b(this.currentAccount) > 0) {
            return 1;
        }
        if (xi7.s1(this.currentAccount).a4.getBoolean("news_src_folders_answered", false) || qt7.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final HashSet U1() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof pa7) {
                long B0 = pa7.B0(((pa7) obj).k);
                if (hashSet2.add(Long.valueOf(B0)) && qt7.h(this.currentAccount, B0)) {
                    hashSet.add(Long.valueOf(B0));
                }
            }
        }
        return hashSet;
    }

    public final void V0() {
        wb wbVar = this.C0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.C0.setVisibility(8);
            this.C0.setBackground(null);
            P1(true);
        }
    }

    public final void V1(int i) {
        us7 us7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                ts1 ts1Var = this.x;
                if (ts1Var == null || ts1Var.getCurrentPosition() == i) {
                    vs7 vs7Var = this.b[i];
                    HashSet hashSet = vs7Var.f;
                    if (!hashSet.isEmpty() && (us7Var = vs7Var.g) != null && us7Var.getChildCount() != 0) {
                        us7 us7Var2 = vs7Var.g;
                        int round = Math.round(O0(i));
                        int height = us7Var2.getHeight() - us7Var2.getPaddingBottom();
                        View m = us7Var2.g3.m(0);
                        if (m == null || m.getTop() < round - bm.M(1.0f)) {
                            int i2 = -1;
                            if (us7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < us7Var2.getChildCount(); i3++) {
                                    View childAt = us7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - bm.M(1.0f) && childAt.getBottom() <= bm.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        sgc G = us7Var2.h3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof pa7) {
                                                String G1 = G1(((pa7) obj).k);
                                                if (hashSet.contains(G1)) {
                                                    hashSet2.add(G1);
                                                }
                                            }
                                        }
                                    }
                                    hashSet.retainAll(hashSet2);
                                    return;
                                }
                                return;
                            }
                        }
                        hashSet.clear();
                    }
                }
            }
        }
    }

    public final boolean W0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            vs7 vs7Var = this.b[i];
            if ((i == 2 || vs7Var.B) && vs7Var.a.isEmpty()) {
                if (i == 2 || !vs7Var.x) {
                    if (vs7Var.s || !vs7Var.t) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void W1(int i) {
        vs7 vs7Var;
        us7 us7Var;
        fu7 fu7Var;
        if (i == 0 && fu7.f(this.currentAccount) && (us7Var = (vs7Var = this.b[i]).g) != null && us7Var.h3 != null) {
            int K0 = us7Var.g3.K0();
            int M0 = vs7Var.g.g3.M0();
            if (K0 >= 0) {
                int size = vs7Var.g.h3.E.size();
                while (true) {
                    fu7Var = this.o0;
                    if (K0 > M0 || K0 >= size) {
                        break;
                    }
                    sgc G = vs7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof pa7) {
                            TLRPC.Message message = ((pa7) obj).k;
                            int i2 = fu7Var.a;
                            if (fu7.d(message) && fu7.f(i2) && !fu7Var.l) {
                                du7.b(i2).c(new au7(fu7Var, message, (byte) 1));
                            }
                        }
                    }
                    K0++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    sgc G2 = vs7Var.g.h3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof pa7) {
                            TLRPC.Message message2 = ((pa7) obj2).k;
                            int i5 = fu7Var.a;
                            if (fu7.d(message2) && fu7.f(i5) && !fu7Var.l) {
                                String g = fu7.g(message2);
                                if (!fu7Var.c.containsKey(g) && !fu7Var.d.containsKey(g)) {
                                    du7.b(i5).c(new au7(fu7Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!a1(z)) {
            vs7[] vs7VarArr = this.b;
            int length = vs7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    us7 us7Var = vs7VarArr[i].g;
                    if (js8.A(us7Var) && us7Var.v3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.O) {
                        ts1 ts1Var = this.x;
                        if (ts1Var != null && this.simpleActionBar != null && !ts1Var.q()) {
                            this.simpleActionBar.getLocationOnScreen(new int[2]);
                            if (motionEvent.getRawY() < this.simpleActionBar.getHeight() + iArr[1] || z || this.x.getCurrentPosition() <= 0) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean X0() {
        if (!this.V.b()) {
            for (ws7 ws7Var : this.W.values()) {
                if (ws7Var.b()) {
                    return true;
                }
            }
            for (ws7 ws7Var2 : this.X.values()) {
                if (ws7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void Y1(vs7 vs7Var) {
        us7 us7Var = vs7Var.g;
        if (us7Var != null) {
            us7Var.h3.O(true);
        }
        if (vs7Var.g != null && fu7.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                vs7[] vs7VarArr = this.b;
                if (i < vs7VarArr.length) {
                    if (vs7VarArr[i] == vs7Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                vs7Var.g.post(new yr7(this, i, (byte) 0));
            }
        }
    }

    public final boolean Z0(int i, pa7 pa7Var) {
        float f;
        ws7 ws7Var = (ws7) this.W.get(C1(i, pa7Var));
        if (ws7Var != null) {
            f = ws7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void Z1(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.Z1(boolean):void");
    }

    public final boolean a1(boolean z) {
        us7 us7Var;
        vs7 vs7Var;
        if (kh6.a0 == z) {
            boolean z2 = this.O;
            vs7[] vs7VarArr = this.b;
            if (z2) {
                vs7Var = vs7VarArr[2];
            } else {
                ts1 ts1Var = this.x;
                if (ts1Var != null) {
                    vs7Var = vs7VarArr[ts1Var.getCurrentPosition()];
                } else {
                    us7Var = null;
                    if (!js8.A(us7Var) && us7Var.p3) {
                        return true;
                    }
                }
            }
            us7Var = vs7Var.g;
            return !js8.A(us7Var) ? false : false;
        }
        return false;
    }

    public final void a2(boolean z) {
        int i;
        ia9 ia9Var;
        eua euaVar = this.M;
        if (euaVar != null) {
            if (this.U) {
                i = 2131747977;
            } else {
                i = 2131747974;
            }
            euaVar.setContentDescription(kh6.M0(i, null));
            la9 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.t0 == null) {
                ia9 ia9Var2 = new ia9(2131624091, bm.M(24.0f), bm.M(24.0f));
                ia9Var2.N(iconView);
                ia9Var2.F(true);
                ia9Var2.h = true;
                ia9Var2.G(0);
                this.t0 = ia9Var2;
                ia9 ia9Var3 = new ia9(2131624088, bm.M(24.0f), bm.M(24.0f));
                ia9Var3.N(iconView);
                ia9Var3.F(true);
                ia9Var3.h = true;
                ia9Var3.G(0);
                this.u0 = ia9Var3;
            }
            if (this.U) {
                ia9Var = this.u0;
            } else {
                ia9Var = this.t0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.t0.I(0);
                this.u0.I(0);
                iconView.setImageDrawable(ia9Var);
                ia9Var.start();
                return;
            }
            ia9Var.stop();
            ia9Var.J(ia9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(ia9Var);
        }
    }

    public final void b1(us7 us7Var) {
        this.n0 = null;
        if (this.b[1].g != us7Var) {
            return;
        }
        us7Var.h3.O(false);
        us7Var.z0(0);
        us7Var.setTranslationY(bm.M(12.0f));
        us7Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t63.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void b2(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.b2(int, boolean):void");
    }

    public final void c1(int r29, defpackage.vs7 r30, android.content.Context r31, java.util.ArrayList r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.c1(int, vs7, android.content.Context, java.util.ArrayList):void");
    }

    public final void c2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(O0(i) - bm.M(4.0f));
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 11));
        dua E = this.simpleActionBar.E();
        this.T = E;
        if (this.U) {
            i = 2131232460;
        } else {
            i = 2131232462;
        }
        this.M = E.a(1, i);
        a2(false);
        this.simpleActionBar.setBackButtonImage(2131232461);
        this.simpleActionBar.setBackButtonContentDescription(kh6.M0(2131747958, null));
        FrameLayout i46Var = new i46((byte) 6, context, this);
        wr7 wr7Var = new wr7(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(i46Var, wr7Var);
        int i2 = nwb.d6;
        lxb.h(i2, getResourceProvider(), i46Var);
        this.fragmentView = i46Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        ts1 ts1Var = new ts1((byte) 4, context, this);
        this.x = ts1Var;
        ts1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new jo0((byte) 3, context, this));
        i46Var.addView(this.x, k1f.e(-1, -1, 119));
        vs7[] vs7VarArr = this.b;
        vs7VarArr[2].g = B0(context, 2);
        vs7VarArr[2].g.setAlpha(0.0f);
        vs7VarArr[2].g.setVisibility(8);
        i46Var.addView(vs7VarArr[2].g, k1f.c(-1.0f, -1));
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        ts1 ts1Var2 = this.x;
        xta xtaVar = this.simpleActionBar;
        iwb iwbVar = this.resourceProvider;
        baseSimpleGlass.n = i46Var;
        baseSimpleGlass.o = ts1Var2;
        baseSimpleGlass.a.c(ts1Var2);
        baseSimpleGlass.l(i46Var, xtaVar, iwbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(T0(false));
        getBaseSimpleGlass().p = new mh0(this, i46Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        ps7 ps7Var = new ps7(this, context);
        this.L = ps7Var;
        ps7Var.setImportantForAccessibility(2);
        i46Var.addView(this.L, i46Var.indexOfChild(this.simpleActionBar), k1f.e(-1, 0, 48));
        ol3 ol3Var = new ol3(context, this.resourceProvider, (byte) 1);
        ol3Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        ol3Var.setPivotX(0.0f);
        ol3Var.setPivotY(0.0f);
        String M0 = kh6.M0(2131745500, null);
        n7 n7Var = ol3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(kh6.M0(2131745500, null));
        qm0 c = getBaseSimpleGlass().c.c(ol3Var, null, false);
        c.q(T0(false));
        ol3Var.setupBlurredBackground(c);
        ol3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new cu0(this, (byte) 15));
        ol3Var.setCloseButtonOnClickListener(new zr7(this, (byte) 0));
        ol3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new sl6(this, (byte) 5));
        this.E = ol3Var;
        i46Var.addView(ol3Var, i46Var.indexOfChild(this.L), k1f.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? rj4Var = new rj4(context, this.resourceProvider);
        qm0 c2 = getBaseSimpleGlass().c.c(rj4Var, null, false);
        c2.q(T0(true));
        c2.s(bm.M(18.0f));
        c2.r(bm.M(6.666f));
        rj4Var.setBlurredBackground(c2);
        rj4Var.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        rj4Var.setDelegate(new cv4(this));
        rj4Var.a(0, 0, kh6.M0(2131747973, null));
        rj4Var.a(1, 1, kh6.M0(2131754355, null));
        rj4Var.G.setItemAnimator(null);
        rj4Var.J.f();
        rj4Var.j(1.0f, 0);
        this.y = rj4Var;
        this.simpleActionBar.addView((View) rj4Var, k1f.e(-2, -2, 1));
        sm0 sm0Var = this.E0;
        if (sm0Var == null) {
            s45 s45Var = new s45();
            this.a = s45Var;
            s45Var.a(getThemedColor(i2));
            sm0 sm0Var2 = new sm0(s45Var, s45Var, s45Var);
            this.E0 = sm0Var2;
            sm0Var = sm0Var2;
        }
        mz8 mz8Var = new mz8(context);
        this.I = mz8Var;
        qm0 c3 = sm0Var.c(mz8Var, new jm0(i2, this.resourceProvider), false);
        c3.r(bm.M(8.0f));
        c3.s(bm.M(22.0f));
        this.I.setBackground(c3);
        w7f.b(this.I, 0.02f, 1.2f);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.J = l61Var;
        l61Var.setUseWrapContent(true);
        this.J.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(kh6.M0(2131747959, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, k1f.e(-2, -1, 17));
        this.I.setOnClickListener(new xr7(this, (byte) 0));
        i46Var.addView(this.I, k1f.e(-2, 60, 81));
        this.K = null;
        Z1(false);
        r1();
        setBulletinDelegate(new ez(this, (byte) 13));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.f0;
        if (currentPosition != i3) {
            this.g0 = true;
            this.x.setPosition(i3);
            this.g0 = false;
        }
        return i46Var;
    }

    public final void d1(int r29, defpackage.vs7 r30, defpackage.sgc r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.d1(int, vs7, sgc, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void d2(int i) {
        vs7 vs7Var;
        int f1;
        String str;
        vs7 vs7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        us7 us7Var = vs7Var2.g;
        int i2 = 0;
        while (us7Var != null && i2 < us7Var.getChildCount()) {
            View childAt = us7Var.getChildAt(i2);
            if (childAt instanceof qc4) {
                qc4 qc4Var = (qc4) childAt;
                if (qc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    pa7 message = qc4Var.getMessage();
                    float y = childAt.getY() + us7Var.getTranslationY();
                    pd4 pd4Var = (pd4) vs7Var2.d.get(G1(message.k));
                    long B0 = pa7.B0(message.k);
                    Integer num = (Integer) vs7Var2.e.get(G1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = us7Var.getPaddingTop();
                    vs7Var = vs7Var2;
                    float height2 = us7Var.getHeight() - Math.max(us7Var.getPaddingBottom(), this.P);
                    if (pd4Var == null) {
                        pd4Var = F0;
                    }
                    pa7 message2 = qc4Var.getMessage();
                    if (!Z0(i, message2)) {
                        str = "card";
                    } else {
                        ws7 ws7Var = (ws7) this.X.get(C1(i, message2));
                        if (qc4Var.U && qc4Var.C0 > qc4Var.D0 && (ws7Var == null || ws7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    qd4 a = lue.a(B0, i3, j, y, height, paddingTop, height2, new pd4(pd4Var.a, pd4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    vs7Var2 = vs7Var;
                }
            }
            vs7Var = vs7Var2;
            i2++;
            vs7Var2 = vs7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final java.lang.Boolean e1(final int r21, defpackage.sgc r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.e1(int, sgc, android.view.View):java.lang.Boolean");
    }

    public final void e2() {
        ts1 ts1Var;
        int i;
        int i2;
        float f;
        View view;
        int i3;
        if (this.E != null && (ts1Var = this.x) != null) {
            int currentPosition = ts1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float U1 = bm.U1(M1(currentPosition), M1(i), abs);
            float M0 = (M0() - bm.M(9.0f)) - U1;
            float P0 = P0();
            this.E.setTranslationY(bm.U1(M0, P0, this.F));
            this.x.setTranslationY((P0 - M0) * this.F);
            float U12 = bm.U1(1.0f - (U1 / bm.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(U12);
            ol3 ol3Var = this.E;
            int i4 = 4;
            if (U12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            ol3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            ol3 ol3Var2 = this.E;
            if (this.F > 0.0f) {
                f = bm.M(1.0f);
            } else {
                f = 0.0f;
            }
            ol3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            ns7 ns7Var = this.y;
            if (ns7Var != null) {
                ns7Var.setAlpha(f3);
            }
            dua duaVar = this.T;
            if (duaVar != null) {
                duaVar.setAlpha(f3);
                dua duaVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                duaVar2.setVisibility(i3);
                xta xtaVar = this.simpleActionBar;
                if (xtaVar != null) {
                    xtaVar.setMenuPillAlpha(f3);
                }
            }
            xta xtaVar2 = this.simpleActionBar;
            if (xtaVar2 != null) {
                view = xtaVar2.getBackButton();
            } else {
                view = null;
            }
            if (view != null) {
                view.setAlpha(f3);
                if (f3 > 0.0f) {
                    i4 = 0;
                }
                view.setVisibility(i4);
                this.simpleActionBar.invalidate();
            }
            c2(0);
            c2(1);
        }
    }

    public final void f1() {
        int K0 = K0();
        if (K0 == 2) {
            if (this.i0 == 0) {
                if (this.n0 == null) {
                    this.n0 = U1();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = qt7.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((di7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.j0);
                hashSet2.retainAll(hashSet);
                qt7.n(this.currentAccount, hashSet, hashSet2);
                this.i0 = (byte) 2;
                Y1(this.b[1]);
                Z1(true);
                qt7.l(this.currentAccount, new as7(this, (byte) 1));
            }
        } else if (K0 == 3) {
            m0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                Z1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new qr7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final bt7 g0(int i) {
        boolean z;
        if (i >= 0) {
            bt7[] bt7VarArr = this.s0;
            if (i < bt7VarArr.length) {
                if (bt7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bt7VarArr[i] = new bt7(i2, z);
                }
                return bt7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void g1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        vs7[] vs7VarArr = this.b;
        if (!z) {
            this.r = true;
            Y1(vs7VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        qt7 e = qt7.e(i);
        e.i = true;
        e.h = tL_interestCategories;
        e.r(i);
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(tL_interestCategories.categories);
        if (!this.f) {
            HashSet hashSet = this.d;
            HashSet hashSet2 = this.e;
            if (hashSet.equals(hashSet2)) {
                hashSet.clear();
                hashSet.addAll(tL_interestCategories.selected);
                hashSet2.clear();
                hashSet2.addAll(tL_interestCategories.selected);
            }
        }
        Z1(false);
        Y1(vs7VarArr[0]);
    }

    public final void h1(org.telegram.tgnet.TLObject r19, defpackage.vs7 r20, int r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs7.h1(org.telegram.tgnet.TLObject, vs7, int, java.lang.String, boolean):void");
    }

    public final boolean i0(vs7 vs7Var, pa7 pa7Var, int i) {
        TLRPC.Message message = pa7Var.k;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = pa7.B0(message) + ":" + message.id;
            HashSet hashSet = vs7Var.b;
            ArrayList arrayList = vs7Var.a;
            if (hashSet.add(str)) {
                if (vs7Var == this.b[2]) {
                    pa7Var.L5(this.R, true);
                }
                HashMap hashMap = vs7Var.e;
                String G1 = G1(message);
                int i2 = message.id;
                Integer num = (Integer) hashMap.get(G1);
                if (num == null || i2 < num.intValue()) {
                    hashMap.put(G1, Integer.valueOf(i2));
                }
                if (message.grouped_id != 0) {
                    long B0 = pa7.B0(pa7Var.k);
                    long j = pa7Var.k.grouped_id;
                    int i3 = 0;
                    while (true) {
                        IdentityHashMap identityHashMap = vs7Var.c;
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        if (obj instanceof pa7) {
                            pa7 pa7Var2 = (pa7) obj;
                            TLRPC.Message message2 = pa7Var2.k;
                            if (message2.grouped_id == j && pa7.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(pa7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = bh4.t(pa7Var2);
                                }
                                arrayList2.add(pa7Var);
                                Collections.sort(arrayList2, new bs7((byte) 0));
                                if (TextUtils.isEmpty(pa7Var2.k.message) && !TextUtils.isEmpty(pa7Var.k.message)) {
                                    identityHashMap.remove(pa7Var2);
                                    arrayList.set(i3, pa7Var);
                                } else {
                                    pa7Var = pa7Var2;
                                }
                                identityHashMap.put(pa7Var, arrayList2);
                                return true;
                            }
                        }
                        i3++;
                    }
                }
                if (i < 0) {
                    arrayList.add(pa7Var);
                    return true;
                }
                arrayList.add(i, pa7Var);
                return true;
            }
        }
        return false;
    }

    public final void i1(TLObject tLObject, vs7 vs7Var, int i) {
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList;
        us7 us7Var;
        View view;
        if (!this.h) {
            if (tLObject instanceof TL_feed.FeedMessages) {
                qt7.a(this.currentAccount, qt7.p((TL_feed.FeedMessages) tLObject));
            }
            vs7Var.C = false;
            HashSet hashSet = vs7Var.f;
            ArrayList arrayList2 = vs7Var.a;
            if (!vs7Var.s || !vs7Var.x) {
                boolean S0 = S0(vs7Var);
                Long l = null;
                if (S0 && (us7Var = vs7Var.g) != null) {
                    if (us7Var.getChildCount() > 0) {
                        i2 = vs7Var.g.g3.K0();
                        if (i2 >= 0) {
                            view = vs7Var.g.g3.m(i2);
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i3 = view.getTop() - vs7Var.g.getPaddingTop();
                        }
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                    if (i != 0 && (tLObject instanceof TL_feed.ForYouFeed)) {
                        TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject;
                        if ((forYouFeed.flags & 1) != 0) {
                            l = Long.valueOf(forYouFeed.recommendation_id);
                        }
                        s0(forYouFeed.users, forYouFeed.chats);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList<TL_feed.FeedItem> arrayList4 = forYouFeed.items;
                        int size = arrayList4.size();
                        int i4 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        while (i6 < size) {
                            TL_feed.FeedItem feedItem = arrayList4.get(i6);
                            i6++;
                            TL_feed.FeedItem feedItem2 = feedItem;
                            ArrayList<TL_feed.FeedItem> arrayList5 = arrayList4;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                                TLRPC.Message message = ((TL_feed.TL_feedItemMessage) feedItem2).message;
                                arrayList = arrayList2;
                                i5++;
                                q0(vs7Var, Collections.singletonList(message), new pd4(l, i5, "preview"));
                                int size2 = arrayList.size();
                                if (j0(vs7Var, message, i4)) {
                                    if (arrayList.size() > size2) {
                                        i4++;
                                    }
                                    arrayList3.add(G1(message));
                                }
                            } else {
                                arrayList = arrayList2;
                                if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                    ArrayList<TLRPC.Message> arrayList6 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                    if (arrayList6 != null) {
                                        i5++;
                                        q0(vs7Var, arrayList6, new pd4(l, i5, "preview"));
                                    }
                                    TLRPC.Message A1 = A1(arrayList6);
                                    int size3 = arrayList.size();
                                    if (j0(vs7Var, A1, i4)) {
                                        if (arrayList.size() > size3) {
                                            i4++;
                                        }
                                        if (A1 != null) {
                                            arrayList3.add(G1(A1));
                                        }
                                    }
                                    if (arrayList6 != null) {
                                        int size4 = arrayList6.size();
                                        int i7 = 0;
                                        while (i7 < size4) {
                                            TLRPC.Message message2 = arrayList6.get(i7);
                                            i7++;
                                            ArrayList<TLRPC.Message> arrayList7 = arrayList6;
                                            TLRPC.Message message3 = message2;
                                            if (message3 != A1) {
                                                j0(vs7Var, message3, i4);
                                            }
                                            arrayList6 = arrayList7;
                                        }
                                    }
                                }
                            }
                            arrayList4 = arrayList5;
                            arrayList2 = arrayList;
                        }
                        if (i4 > 0) {
                            if (S0) {
                                hashSet.addAll(arrayList3);
                            }
                            X1(vs7Var);
                            J1(0);
                            us7 us7Var2 = vs7Var.g;
                            if (us7Var2 != null) {
                                us7Var2.h3.O(false);
                                if (S0 && i2 >= 0) {
                                    vs7Var.g.g3.g1(i2 + i4, i3);
                                }
                                vs7Var.g.post(new zr7(this, (byte) 5));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i != 1 && (tLObject instanceof TL_feed.TL_feedMessages)) {
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject;
                        s0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && Y0(feedPosition, vs7Var.H)) {
                            vs7Var.H = tL_feedMessages.read_max_position;
                        }
                        ArrayList<TLRPC.Message> arrayList8 = tL_feedMessages.messages;
                        int size5 = arrayList8.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size5) {
                                TLRPC.Message message4 = arrayList8.get(i8);
                                i8++;
                                TLRPC.Message message5 = message4;
                                if (message5 != null && message5.peer_id != null) {
                                    if (vs7Var.b.contains(pa7.B0(message5) + ":" + message5.id)) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (S0 && !z && tL_feedMessages.messages.size() >= 30) {
                            vs7Var.E = true;
                            b2(1, true);
                            return;
                        }
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList10 = tL_feedMessages.messages;
                        int size6 = arrayList10.size();
                        int i9 = 0;
                        int i10 = 0;
                        while (i10 < size6) {
                            TLRPC.Message message6 = arrayList10.get(i10);
                            i10++;
                            TLRPC.Message message7 = message6;
                            int size7 = arrayList2.size();
                            if (j0(vs7Var, message7, i9)) {
                                if (arrayList2.size() > size7) {
                                    i9++;
                                }
                                arrayList9.add(G1(message7));
                            }
                        }
                        if (i9 > 0) {
                            if (S0 && vs7Var.H == null) {
                                hashSet.addAll(arrayList9);
                            }
                            X1(vs7Var);
                            J1(1);
                            us7 us7Var3 = vs7Var.g;
                            if (us7Var3 != null) {
                                us7Var3.h3.O(false);
                                if (S0 && i2 >= 0) {
                                    vs7Var.g.g3.g1(i2 + i9, i3);
                                }
                                vs7Var.g.post(new zr7(this, (byte) 6));
                                return;
                            }
                            return;
                        }
                        b2(1, true);
                        return;
                    }
                }
                i2 = -1;
                i3 = 0;
                if (i != 0) {
                }
                if (i != 1) {
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(vs7 vs7Var, TLRPC.Message message, int i) {
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            HashSet hashSet = vs7Var.b;
            if (!hashSet.contains(pa7.B0(message) + ":" + message.id)) {
                return i0(vs7Var, new pa7(this.currentAccount, message, false, false), i);
            }
        }
        return false;
    }

    public final rc4 j1(Context context, boolean z) {
        return new rc4(this.resourceProvider, context, !z);
    }

    public final void k1(TLObject tLObject, TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(tL_feed_setInterestCategories.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = tL_feed_setInterestCategories.category_ids;
            TL_feed.TL_interestCategories f = qt7.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                qt7.e(i).r(i);
            }
            this.s = true;
            vs7[] vs7VarArr = this.b;
            for (int size = vs7VarArr[0].a.size() - 1; size >= 0; size--) {
                if (vs7VarArr[0].a.get(size) instanceof TL_feed.TL_feedItemInterestCategories) {
                    vs7VarArr[0].a.remove(size);
                }
            }
            Y1(vs7VarArr[0]);
            e41 Q = m41.b0(this).Q(2131623990, 36, kh6.M0(2131747967, null));
            i31 i31Var = Q.e;
            Q.l = true;
            i31Var.pillStyle = true;
            i31Var.f();
            if (i31Var instanceof l31) {
                int themedColor = getThemedColor(nwb.wj);
                ((l31) i31Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            kwb.x(null, 2131747968, m41.b0(this), null);
        }
        Z1(true);
    }

    public final void l0(boolean z) {
        if (this.i0 != 0) {
            return;
        }
        if (this.n0 == null) {
            this.n0 = U1();
        }
        int i = this.currentAccount;
        if (!xi7.s1(i).a4.getBoolean("news_src_archive_answered", false)) {
            xi7.s1(i).a4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        qt7 e = qt7.e(i);
        e.a = z;
        e.q(i);
        if (T1() != 2) {
            this.i0 = (byte) 1;
        }
        this.m0 = false;
        Y1(this.b[1]);
        qt7.l(this.currentAccount, new as7(this, (byte) 1));
    }

    public final void l1() {
        kj5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void m0(boolean z) {
        if (this.q0) {
            return;
        }
        if (z) {
            qt7.o(this.currentAccount, this.r0);
        }
        int i = this.currentAccount;
        if (!xi7.s1(i).a4.getBoolean("news_tr_answered", false)) {
            xi7.s1(i).a4.edit().putBoolean("news_tr_answered", true).apply();
        }
        qt7 e = qt7.e(i);
        e.d = z;
        e.q(i);
        this.q0 = true;
        Y1(this.b[0]);
        Z1(true);
        if (z) {
            qt7.k(this.currentAccount, new as7(this, (byte) 0));
        } else {
            bm.g3(new zr7(this, (byte) 3), 420L);
        }
        p0();
    }

    public final void m1(wz5 wz5Var, at7 at7Var) {
        wz5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = at7Var.b;
            m41 b0 = m41.b0(this);
            iwb iwbVar = this.resourceProvider;
            zr7 zr7Var = new zr7(this, (byte) 7);
            js7 js7Var = new js7(this, at7Var, (byte) 3);
            int i2 = tj9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(parentActivity, iwbVar, 0L, bArr, js7Var, b0, zr7Var, i));
        }
    }

    public final void n0(int i) {
        View m;
        float U0;
        float U02;
        float max;
        rs7 rs7Var = this.Y[i];
        us7 us7Var = this.b[i].g;
        if (rs7Var != null && us7Var != null && (m = us7Var.g3.m(rs7Var.e)) != null) {
            boolean z = rs7Var.h;
            ws7 ws7Var = this.V;
            if (z) {
                float U03 = U0(m, -1.0f);
                float f = rs7Var.i - (rs7Var.j * U03);
                float f2 = rs7Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (ws7Var.a - f2) / (1.0f - f2)));
                }
                float f3 = rs7Var.n;
                float f4 = 1.0f - max;
                U0 = f3 - (Math.max(0.0f, f3 - rs7Var.l) * f4);
                float f5 = rs7Var.o;
                float max2 = (Math.max(0.0f, rs7Var.m - f5) * f4) + f5;
                if (f + U03 > max2) {
                    f = max2 - U03;
                }
                if (f >= U0) {
                    U0 = f;
                }
            } else {
                if (!rs7Var.d) {
                    rs7Var.b = Math.round(U02) - ((rs7Var.f + rs7Var.g) - (U0(m, ws7Var.b) / 2.0f));
                    rs7Var.d = true;
                }
                U0 = ((rs7Var.f + rs7Var.g) - (U0(m, -1.0f) / 2.0f)) + rs7Var.b;
            }
            rs7Var.a = U0;
            rs7Var.c = true;
            us7Var.g3.g1(rs7Var.e, Math.round(U0) - us7Var.getPaddingTop());
        }
    }

    public final void n1() {
        if (this.q0) {
            return;
        }
        this.p0 = true;
        HashSet hashSet = this.r0;
        hashSet.clear();
        HashSet g = qt7.g(this.currentAccount);
        if (g == null) {
            g = qt7.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(fu7.l(this.currentAccount));
        Y1(this.b[0]);
        Z1(true);
    }

    public final void o0(int i, hl4 hl4Var) {
        if (!this.h) {
            vs7 vs7Var = this.b[i];
            vs7Var.A = false;
            vs7Var.B = true;
            hl7 hl7Var = (hl7) hl4Var.b;
            if (hl7Var != null && ((ArrayList) hl4Var.c) != null && vs7Var.a.isEmpty() && !((ArrayList) hl4Var.c).isEmpty()) {
                ArrayList arrayList = (ArrayList) hl4Var.c;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    i0(vs7Var, (pa7) obj, -1);
                }
                vs7Var.G = hl7Var.d;
                vs7Var.H = hl7Var.e;
                vs7Var.t = true;
                us7 us7Var = vs7Var.g;
                if (us7Var != null) {
                    us7Var.h3.O(false);
                    vs7Var.g.post(new yr7(this, i, (byte) 4));
                }
                v1(i);
            } else if (!vs7Var.t) {
                s1(i, false);
            } else if (vs7Var.D) {
                v1(i);
            }
        }
    }

    public final void o1(String str) {
        if (str.equals(fu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.r0;
        if (equals) {
            y3f.b(this, fd4.P, fu7.l(this.currentAccount), new HashSet(hashSet), null, new as7(this, (byte) 7));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        Y1(this.b[0]);
        Z1(true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.N) {
            if (z) {
                x0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).w()) {
            return;
        }
        V0();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, dv7.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, dv7.R);
        getNotificationCenter().b(this, dv7.S);
        getNotificationCenter().b(this, dv7.r);
        boolean z = qt7.e(this.currentAccount).c;
        this.f0 = z ? 1 : 0;
        if (!z || z) {
            hl4[] hl4VarArr = this.D0;
            if (hl4VarArr[z ? 1 : 0] == null) {
                vs7 vs7Var = this.b[z ? 1 : 0];
                if (!vs7Var.A && !vs7Var.B) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    ml7 a0 = ml7.a0(i2);
                    a0.a.b(new yb5(a0, z ? 1 : 0, new rr0(i2, obj, (byte) 3), (byte) 15));
                    hl4VarArr[z ? 1 : 0] = obj;
                }
            }
        }
        if (fu7.f(this.currentAccount)) {
            Utilities.e.b(new qo3((byte) 21));
        }
        q1();
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        while (true) {
            nd4[] nd4VarArr = this.Z;
            if (i >= nd4VarArr.length) {
                break;
            }
            int i4 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            nd4VarArr[i] = new nd4(i4, str);
            i++;
        }
        bm.g3(this.a0, 100L);
        String i5 = od4.i(this.currentAccount);
        if (i5 != null) {
            od4.e.postRunnable(new xw2(i5, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        nd4[] nd4VarArr;
        vs7[] vs7VarArr;
        HashMap hashMap = this.A0;
        for (ys7 ys7Var : hashMap.values()) {
            getFileLoader().f(ys7Var.b);
        }
        hashMap.clear();
        V0();
        this.h = true;
        bm.r(this.a0);
        xd4 xd4Var = this.b0;
        xd4Var.e &= xd4Var.d;
        xd4Var.b();
        for (nd4 nd4Var : this.Z) {
            nd4Var.a.b(false);
            nd4Var.a();
        }
        fya fyaVar = this.V.c;
        if (fyaVar != null) {
            fyaVar.d();
        }
        for (ws7 ws7Var : this.W.values()) {
            fya fyaVar2 = ws7Var.c;
            if (fyaVar2 != null) {
                fyaVar2.d();
            }
        }
        for (ws7 ws7Var2 : this.X.values()) {
            fya fyaVar3 = ws7Var2.c;
            if (fyaVar3 != null) {
                fyaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        zr7 zr7Var = this.S;
        if (zr7Var != null) {
            bm.r(zr7Var);
        }
        getNotificationCenter().n(this, dv7.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, dv7.R);
        getNotificationCenter().n(this, dv7.S);
        getNotificationCenter().n(this, dv7.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (vs7 vs7Var : this.b) {
            hs7 hs7Var = vs7Var.I;
            if (hs7Var != null) {
                bm.r(hs7Var);
                vs7Var.I.run();
            }
            vs7Var.g = null;
            vs7Var.h = null;
            vs7Var.i = null;
            vs7Var.j = null;
            vs7Var.k = null;
            vs7Var.l = null;
            vs7Var.m = null;
            vs7Var.n = null;
            vs7Var.o = null;
            vs7Var.p = null;
            vs7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        ts1 ts1Var;
        super.onResume();
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null || !((ActionBarLayout) jq5Var).w()) {
            V0();
        }
        w0();
        if (this.d0 && (ts1Var = this.x) != null) {
            v1(ts1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            s45 s45Var = this.a;
            if (s45Var != null) {
                s45Var.a(getThemedColor(nwb.d6));
            }
            ol3 ol3Var = this.E;
            if (ol3Var != null) {
                ol3Var.updateColors();
            }
            getThemedColor(nwb.n6);
            for (int i = 0; i < 2; i++) {
                vs7 vs7Var = this.b[i];
                int i2 = nwb.Hi;
                int themedColor = getThemedColor(i2);
                TextView textView = vs7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = vs7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = vs7Var.l;
                if (linearLayout != null) {
                    int M = bm.M(19.0f);
                    int themedColor2 = getThemedColor(nwb.Di);
                    int r1 = nwb.r1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(nwb.i0(M, M, M, M, themedColor2, r1, r1));
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            V0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.C0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.C0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    @Override
    public final void p(sbd sbdVar) {
        int i = sbdVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        Z1(false);
    }

    public final void p0() {
        vs7[] vs7VarArr;
        for (vs7 vs7Var : this.b) {
            if (vs7Var.g != null) {
                for (int i = 0; i < vs7Var.g.getChildCount(); i++) {
                    View childAt = vs7Var.g.getChildAt(i);
                    if (childAt instanceof qc4) {
                        ((qc4) childAt).D(true);
                    }
                }
            }
        }
        W1(0);
    }

    public final void p1() {
        this.glassEngine.g();
    }

    public final void q1() {
        if (!this.h && !xi7.s1(this.currentAccount).a4.getBoolean("news_src_archive_answered", false)) {
            xi7 messagesController = getMessagesController();
            if (!messagesController.V1.get(1) && messagesController.W0(1).size() < 1000) {
                boolean z = messagesController.W1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.X1.get(1)) {
                    messagesController.d3(1, -1, 100, z2, null);
                }
            }
        }
    }

    public final void r0(rd4 rd4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(rd4Var, z, z2);
        od4.c(this.currentAccount, rd4Var, str);
    }

    public final void r1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new ds7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void s0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final void s1(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        os7 os7Var;
        vs7 vs7Var = this.b[i];
        if (!this.h) {
            if (vs7Var.s) {
                vs7Var.w |= z;
            } else if (z || !vs7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !vs7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                vs7Var.x = z;
                vs7Var.y = z;
                boolean z2 = true;
                if (z) {
                    vs7Var.f.clear();
                    vs7Var.E = false;
                    if (i == 0 || i == 1) {
                        vs7Var.F = System.currentTimeMillis();
                        b2(i, true);
                    }
                } else if (!vs7Var.t && (i == 0 || i == 1)) {
                    vs7Var.F = System.currentTimeMillis();
                }
                if (z && (os7Var = vs7Var.i) != null) {
                    os7Var.setRefreshing(true);
                }
                vs7Var.s = true;
                vs7Var.v = false;
                Y1(vs7Var);
                if (z) {
                    I1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = vs7Var.G;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    if (i != 0 || !z || !vs7Var.z) {
                        z2 = false;
                    }
                    tL_feed_getForYou2.refresh = z2;
                    vs7Var.z = false;
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new og7(this, vs7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void t0(int i) {
        this.B0[i] = -1;
        vs7 vs7Var = this.b[i];
        Iterator it = this.A0.entrySet().iterator();
        while (it.hasNext()) {
            ys7 ys7Var = (ys7) ((Map.Entry) it.next()).getValue();
            if (ys7Var.c == i) {
                ArrayList arrayList = vs7Var.a;
                pa7 pa7Var = ys7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == pa7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(ys7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void t1(int i) {
        if (i == 0 || i == 1) {
            vs7 vs7Var = this.b[i];
            if (!vs7Var.A && !vs7Var.B && !this.h) {
                vs7Var.A = true;
                hl4[] hl4VarArr = this.D0;
                hl4 hl4Var = hl4VarArr[i];
                hl4VarArr[i] = null;
                hl4 hl4Var2 = hl4Var;
                if (hl4Var == null) {
                    int i2 = this.currentAccount;
                    Object obj = new Object();
                    ml7 a0 = ml7.a0(i2);
                    a0.a.b(new yb5(a0, i, new rr0(i2, obj, (byte) 3), (byte) 15));
                    hl4Var2 = obj;
                }
                if (hl4Var2.a) {
                    o0(i, hl4Var2);
                } else {
                    hl4Var2.d = new yb5(this, i, hl4Var2, (byte) 18);
                }
            }
        }
    }

    public final rs7 u0(int i) {
        int S;
        us7 us7Var = this.b[i].g;
        if (us7Var != null && us7Var.getChildCount() != 0 && us7Var.canScrollVertically(-1)) {
            float height = (us7Var.getHeight() - us7Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < us7Var.getChildCount(); i2++) {
                View childAt = us7Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (S = RecyclerView.S(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = S;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void u1(vs7 vs7Var) {
        us7 us7Var;
        int i;
        int i2;
        if (!this.h && (us7Var = vs7Var.g) != null) {
            int K0 = us7Var.g3.K0();
            int M0 = vs7Var.g.g3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    sgc G = vs7Var.g.h3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof pa7) {
                            TLRPC.Message message2 = ((pa7) obj).k;
                            if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K0++;
                }
                if (message != null) {
                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                    feedPosition.date = message.date;
                    feedPosition.peer = message.peer_id;
                    feedPosition.id = message.id;
                    if (Y0(feedPosition, vs7Var.H)) {
                        vs7Var.H = feedPosition;
                        ml7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new sj7(messagesStorage, vs7Var.G, vs7Var.H, (byte) 3));
                        b2(1, true);
                        hs7 hs7Var = vs7Var.I;
                        if (hs7Var != null) {
                            bm.r(hs7Var);
                        }
                        hs7 hs7Var2 = new hs7(this, vs7Var, (byte) 1);
                        vs7Var.I = hs7Var2;
                        bm.g3(hs7Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, pa7 pa7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fu7 fu7Var = this.o0;
        if (i == 0 && pa7Var != null && fu7Var.k(pa7Var.k) == 2 && (j = fu7Var.j(pa7Var.k)) != null && !"?".equals(j)) {
            ndc ndcVar = getMessagesController().l4;
            String l = fu7.l(this.currentAccount);
            ndcVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (pa7Var == null) {
                str = null;
            } else {
                str = pa7.B0(pa7Var.k) + "_" + pa7Var.f1();
            }
            j07.u(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (pa7Var != null && pa7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (pa7Var != null) {
                str2 = pa7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (pa7Var == null) {
                i2 = 0;
            } else {
                i2 = pa7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (pa7Var != null && pa7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = pa7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long B0 = pa7.B0(pa7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (ndcVar.w) {
                    ndcVar.w.put(B0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + ndcVar.getUserConfig().p() + " chatTr=" + ndcVar.r() + " avail=" + ndcVar.v(B0) + " hasSetting=" + ndcVar.a.indexOfKey(B0) + " hidden=" + ndcVar.z(B0) + " restricted=" + ndcVar.w(j) + " chatTo=" + ndcVar.m(B0));
                if (ndcVar.getUserConfig().p() && ndcVar.r() && ndcVar.v(B0) && ndcVar.a.indexOfKey(B0) < 0 && !ndcVar.z(B0) && !ndcVar.w(j)) {
                    synchronized (ndcVar) {
                        ndcVar.b.add(Long.valueOf(B0));
                        ndcVar.e.put(Long.valueOf(B0), j);
                        if (!l.equals(ndcVar.m(B0))) {
                            ndcVar.d.put(Long.valueOf(B0), l);
                        }
                        ndcVar.a.put(B0, Boolean.TRUE);
                    }
                    ndcVar.I();
                    ArrayList arrayList = (ArrayList) ndcVar.n.U.f(B0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            pa7 pa7Var2 = (pa7) obj2;
                            if (pa7Var2 != null && ndcVar.a(pa7Var2.k) && pa7Var2.h6(false)) {
                                dv7.f(ndcVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    dv7.f(ndcVar.currentAccount).k(134, Long.valueOf(B0), Boolean.TRUE);
                }
            }
        }
    }

    public final void v1(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                vs7[] vs7VarArr = this.b;
                vs7 vs7Var = vs7VarArr[i];
                if (!vs7Var.B) {
                    vs7Var.D = true;
                } else if (!S0(vs7Var)) {
                    vs7Var.D = false;
                    vs7Var.F = System.currentTimeMillis();
                } else if (!vs7Var.s && !vs7Var.C) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (i == 0) {
                        long j = vs7Var.F;
                        if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                            vs7Var.D = false;
                            return;
                        }
                    }
                    vs7Var.D = false;
                    vs7Var.F = currentTimeMillis;
                    if (!this.h) {
                        if (i == 0 || i == 1) {
                            vs7 vs7Var2 = vs7VarArr[i];
                            if (!vs7Var2.C && !vs7Var2.s) {
                                vs7Var2.C = true;
                                if (i == 0) {
                                    TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                                    tL_feed_getForYou.limit = 30;
                                    tL_feed_getFeed = tL_feed_getForYou;
                                } else {
                                    TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                                    tL_feed_getFeed2.limit = 30;
                                    tL_feed_getFeed2.offset_position = null;
                                    tL_feed_getFeed = tL_feed_getFeed2;
                                }
                                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new jh7(this, vs7Var2, i)), this.classGuid);
                            }
                        }
                    }
                } else {
                    vs7Var.D = false;
                }
            }
        }
    }

    @Override
    public final void w() {
        int i;
        if (this.O) {
            i = 2;
        } else {
            ts1 ts1Var = this.x;
            if (ts1Var != null) {
                i = ts1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            vs7[] vs7VarArr = this.b;
            if (vs7VarArr[i].g != null) {
                if (i == 1 && vs7VarArr[1].E) {
                    y1(1);
                } else {
                    K1(i);
                }
            }
        }
    }

    public final void w0() {
        vs7[] vs7VarArr;
        int i = this.w;
        int i2 = bna.R0;
        if (i != i2) {
            this.w = i2;
            for (vs7 vs7Var : this.b) {
                us7 us7Var = vs7Var.g;
                if (us7Var != null) {
                    us7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < vs7Var.g.getChildCount(); i3++) {
                        View childAt = vs7Var.g.getChildAt(i3);
                        if (childAt instanceof qc4) {
                            qc4 qc4Var = (qc4) childAt;
                            if (qc4Var.F0 != bna.R0) {
                                pa7 pa7Var = qc4Var.Q;
                                if (pa7Var != null) {
                                    qc4Var.x(pa7Var, qc4Var.R);
                                } else {
                                    qc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void w1() {
        if (!this.h) {
            x1();
            ws7 ws7Var = this.V;
            if (!ws7Var.b()) {
                Iterator it = this.W.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    ws7 ws7Var2 = (ws7) it.next();
                    if (ws7Var2.b()) {
                        z = true;
                    } else if (ws7Var2.b == ws7Var.b) {
                        it.remove();
                    }
                }
                for (ws7 ws7Var3 : this.X.values()) {
                    z |= ws7Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.Y, (Object) null);
                    vs7[] vs7VarArr = this.b;
                    for (vs7 vs7Var : vs7VarArr) {
                        us7 us7Var = vs7Var.g;
                        if (js8.A(us7Var)) {
                            int i = us7.G3;
                            us7Var.S1();
                        }
                    }
                    for (int i2 = 0; i2 < vs7VarArr.length; i2++) {
                        D1(i2);
                        B1(i2);
                    }
                }
            }
        }
    }

    public final void x0() {
        ol3 ol3Var = this.E;
        if (ol3Var != null && this.N) {
            ol3Var.post(new o97(ol3Var, (byte) 17));
            this.E.r.getText().clear();
            bm.w1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            Q1(false);
        }
    }

    public final void x1() {
        int i = 0;
        while (true) {
            vs7[] vs7VarArr = this.b;
            if (i < vs7VarArr.length) {
                us7 us7Var = vs7VarArr[i].g;
                if (us7Var != null) {
                    for (int i2 = 0; i2 < us7Var.getChildCount(); i2++) {
                        View childAt = us7Var.getChildAt(i2);
                        if (childAt instanceof qc4) {
                            ((qc4) childAt).B();
                        } else if (childAt instanceof zb4) {
                            ((zb4) childAt).p();
                        }
                    }
                    n0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void y0(String str) {
        if (bm.g(str)) {
            m41.b0(this).i(kh6.M0(2131743780, null)).j();
        }
    }

    public final void y1(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        vs7 vs7Var = this.b[i];
        if (i == 1 && vs7Var.E) {
            vs7Var.E = false;
            b2(1, true);
            s1(1, true);
            return;
        }
        vs7Var.f.clear();
        b2(i, true);
        K1(i);
    }

    public final FrameLayout z0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(bm.M(24.0f), bm.M(24.0f), bm.M(24.0f), bm.M(24.0f));
        frameLayout.addView(linearLayout, k1f.e(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        linearLayout.addView(lf0Var, k1f.r(130, 130, 1));
        dy6.d0(this.currentAccount).f2(lf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747979;
        } else if (i == 2) {
            i2 = 2131747980;
        } else {
            i2 = 2131747981;
        }
        textView.setText(kh6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(bm.o());
        lxb.X(textView, nwb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = js8.m(linearLayout, textView, k1f.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747982;
        } else if (i == 2) {
            i3 = 2131747983;
        } else {
            i3 = 2131747984;
        }
        m.setText(kh6.M0(i3, null));
        m.setTextSize(14.0f);
        lxb.X(m, nwb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void z1(at7 at7Var) {
        bt7 bt7Var;
        if (!TextUtils.isEmpty(at7Var.f) && getParentActivity() != null) {
            bt7[] bt7VarArr = this.s0;
            int length = bt7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    bt7Var = bt7VarArr[i];
                    if (bt7Var != null && (bt7Var.d.contains(at7Var) || bt7Var.c.contains(at7Var))) {
                        break;
                    }
                    i++;
                } else {
                    bt7Var = null;
                    break;
                }
            }
            if (bt7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = at7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(bt7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            v11.t(getParentActivity(), Uri.parse(at7Var.f), true, false, false, null, null, false, getMessagesController().n4.L2.f, false, false);
        }
    }

    @Override
    public final void x() {
    }
}
