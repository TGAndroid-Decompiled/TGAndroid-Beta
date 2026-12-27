package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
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
import java.lang.ref.WeakReference;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class y08 extends e implements kw6, a38, t8f {
    public static final oi4 K0 = new oi4(null, 0, null);
    public qj9 A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public int E0;
    public ns5 F0;
    public final HashMap G0;
    public mp3 H;
    public final int[] H0;
    public float I;
    public wb I0;
    public ValueAnimator J;
    public go0 J0;
    public int K;
    public k79 L;
    public z71 M;
    public Boolean N;
    public o08 O;
    public u4b P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public yz7 V;
    public t4b W;
    public boolean X;
    public final v08 Y;
    public final HashMap Z;
    public bb5 a;
    public final HashMap a0;
    public final u08[] b;
    public final q08[] b0;
    public final ArrayList c;
    public final mi4[] c0;
    public final HashSet d;
    public final yz7 d0;
    public final HashSet e;
    public final xi4 e0;
    public boolean f;
    public String f0;
    public boolean g0;
    public boolean h;
    public int h0;
    public long i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public boolean n;
    public byte n0;
    public final HashSet o0;
    public final HashSet p0;
    public int q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public HashSet s0;
    public boolean t0;
    public final e28 u0;
    public boolean v0;
    public int w;
    public boolean w0;
    public zt1 x;
    public final HashSet x0;
    public m08 y;
    public final a18[] y0;
    public qj9 z0;

    public y08() {
        super(null);
        float f;
        this.b = new u08[]{new u08(), new u08(), new u08()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = pxa.S0;
        this.U = "";
        boolean z = kq7.g1().getBoolean("news_expanded", false);
        this.X = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Y = new v08(this, f, f);
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new q08[3];
        this.c0 = new mi4[3];
        this.d0 = new yz7(this, (byte) 12);
        this.e0 = new xi4(new bv3((byte) 27), new hg3(ni4.i(this.currentAccount), (byte) 1));
        this.h0 = -1;
        this.o0 = new HashSet();
        this.p0 = new HashSet();
        this.q0 = 1;
        this.u0 = new e28(this.currentAccount, new zz7(this, (byte) 5));
        this.x0 = new HashSet();
        this.y0 = new a18[2];
        this.B0 = -1;
        this.E0 = -1;
        this.G0 = new HashMap();
        this.H0 = new int[]{-1, -1, -1};
    }

    public static String I1(int i, vh7 vh7Var) {
        return i + "_" + vh7.E0(vh7Var.k) + "_" + vh7Var.i1();
    }

    public static String M1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(vh7.E0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static String N1(u08 u08Var, int i) {
        ArrayList arrayList = u08Var.a;
        HashSet hashSet = u08Var.b;
        vh7 vh7Var = (vh7) arrayList.remove(i);
        ArrayList arrayList2 = (ArrayList) u08Var.c.remove(vh7Var);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                vh7 vh7Var2 = (vh7) obj;
                if (vh7Var2 != null && vh7Var2.k != null) {
                    hashSet.remove(vh7.E0(vh7Var2.k) + ":" + vh7Var2.k.id);
                }
            }
        } else {
            hashSet.remove(vh7.E0(vh7Var.k) + ":" + vh7Var.k.id);
        }
        String M1 = M1(vh7Var.k);
        u08Var.d.remove(M1);
        u08Var.e.remove(M1);
        return M1;
    }

    public static boolean W0(u08 u08Var) {
        ArrayList arrayList = u08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof e3c) {
                return true;
            }
        }
        return false;
    }

    public static boolean X0(u08 u08Var) {
        ArrayList arrayList = u08Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof vh7) {
                return true;
            }
        }
        return false;
    }

    public static float Z0(View view, float f) {
        int height;
        if (view instanceof qh4) {
            qh4 qh4Var = (qh4) view;
            if (f < 0.0f) {
                f = qh4Var.getProgress();
            }
            height = an.Y1(Math.max(0.0f, Math.min(1.0f, f)), qh4Var.k0, qh4Var.l0);
        } else if (view instanceof zg4) {
            zg4 zg4Var = (zg4) view;
            if (f < 0.0f) {
                f = zg4Var.getProgress();
            }
            int i = zg4Var.V.p;
            int i2 = zg4Var.W.p;
            return (1.0f - zg4Var.j0) * an.Y1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean d1(h3c h3cVar, h3c h3cVar2) {
        int i;
        int i2;
        if (h3cVar2 != null && (i = h3cVar.date) <= (i2 = h3cVar2.date)) {
            if (i != i2 || h3cVar.id <= h3cVar2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void f2(u08 u08Var) {
        ArrayList arrayList = u08Var.a;
        int i = 0;
        int i2 = 0;
        while (i < arrayList.size()) {
            if ((arrayList.get(i) instanceof vh7) && (i2 = i2 + 1) > 300) {
                N1(u08Var, i);
                i--;
            }
            i++;
        }
    }

    public static krd i0(y08 y08Var) {
        return y08Var.resourceProvider;
    }

    public static krd j0(y08 y08Var) {
        return y08Var.resourceProvider;
    }

    public static void p0(di4 di4Var, int i, HashSet hashSet) {
        String lowerCase;
        ArrayList arrayList = di4Var.i;
        String l = e28.l(i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(l);
        String l2 = e28.l(i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList o = l9e.o(l2);
        int size = o.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = o.get(i3);
            i3++;
            String i4 = e28.i(((d9e) obj).a);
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
            String H0 = a8e.H0(str3);
            if (H0 == null) {
                H0 = str3;
            }
            arrayList.add(new bi4(H0, str3, null));
            if (str3.equals(l) || hashSet.contains(str3)) {
                di4Var.j.add(str3);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131747830, null).concat(" ￼"));
        hr2 hr2Var = new hr2(2131232464, 2);
        hr2Var.c(an.M(12.0f));
        spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        arrayList.add(new bi4(spannableStringBuilder, "more", null));
    }

    public static void r0(ViewGroup viewGroup, boolean z) {
        float f;
        c57 c57Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(d93.h);
        if (z) {
            c57Var = null;
        } else {
            c57Var = new c57(viewGroup, (byte) 22);
        }
        interpolator.withEndAction(c57Var).start();
    }

    public static void w0(u08 u08Var, List list, oi4 oi4Var) {
        HashMap hashMap = u08Var.d;
        if (oi4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(M1(message))) {
                    hashMap.put(M1(message), oi4Var);
                }
            }
        }
    }

    public final q08 A0(int i) {
        int U;
        t08 t08Var = this.b[i].h;
        if (t08Var != null && t08Var.getChildCount() != 0 && t08Var.canScrollVertically(-1)) {
            float height = (t08Var.getHeight() - t08Var.getPaddingBottom()) / 2.0f;
            for (int i2 = 0; i2 < t08Var.getChildCount(); i2++) {
                View childAt = t08Var.getChildAt(i2);
                if (childAt.getTop() <= height && childAt.getBottom() >= height && (U = RecyclerView.U(childAt)) != -1) {
                    ?? obj = new Object();
                    obj.e = U;
                    obj.f = height;
                    obj.g = ((childAt.getBottom() + childAt.getTop()) / 2.0f) - height;
                    return obj;
                }
            }
            return null;
        }
        return null;
    }

    public final void A1(int i) {
        if (!this.h) {
            if (i != 0) {
                if (i == 1) {
                    u08[] u08VarArr = this.b;
                    u08 u08Var = u08VarArr[1];
                    if (!u08Var.E) {
                        u08Var.G = true;
                        return;
                    }
                    u08Var.G = false;
                    if (X0(u08Var) && !u08Var.t && !u08Var.F) {
                        u08 u08Var2 = u08VarArr[1];
                        u08Var2.F = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.limit = 30;
                        tLMethod.offset_position = null;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new pk7(this, u08Var2, (byte) 3)), this.classGuid);
                        return;
                    }
                    return;
                }
                return;
            }
            G1();
        }
    }

    public final void B0(int i, vh7 vh7Var) {
        String j;
        String str;
        boolean z;
        int i2;
        TLRPC.Message message;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        e28 e28Var = this.u0;
        if (i == 0 && vh7Var != null && e28Var.k(vh7Var.k) == 2 && (j = e28Var.j(vh7Var.k)) != null && !"?".equals(j)) {
            l9e l9eVar = getMessagesController().o4;
            String l = e28.l(this.currentAccount);
            l9eVar.getClass();
            StringBuilder sb = new StringBuilder("opened ");
            String str2 = null;
            if (vh7Var == null) {
                str = null;
            } else {
                str = vh7.E0(vh7Var.k) + "_" + vh7Var.i1();
            }
            qz6.w(sb, str, " ", j, ">");
            sb.append(l);
            sb.append(" text=");
            if (vh7Var != null && vh7Var.k.translatedText != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" tlang=");
            if (vh7Var != null) {
                str2 = vh7Var.k.translatedToLanguage;
            }
            sb.append(str2);
            sb.append(" edit=");
            if (vh7Var == null) {
                i2 = 0;
            } else {
                i2 = vh7Var.k.edit_date;
            }
            sb.append(i2);
            Log.d("NEWSTR", sb.toString());
            if (vh7Var != null && vh7Var.k != null && !TextUtils.isEmpty(j) && !TextUtils.isEmpty(l) && !j.equals(l) && (tL_textWithEntities = (message = vh7Var.k).translatedText) != null && !TextUtils.isEmpty(tL_textWithEntities.text) && l.equals(message.translatedToLanguage)) {
                long E0 = vh7.E0(vh7Var.k);
                ?? obj = new Object();
                obj.a = message.edit_date;
                obj.b = j;
                obj.c = l;
                obj.d = message.translatedText;
                synchronized (l9eVar.w) {
                    l9eVar.w.put(E0 + "_" + message.id, obj);
                }
                Log.d("NEWSTR", "premium=" + l9eVar.getUserConfig().p() + " chatTr=" + l9eVar.s() + " avail=" + l9eVar.w(E0) + " hasSetting=" + l9eVar.a.indexOfKey(E0) + " hidden=" + l9eVar.A(E0) + " restricted=" + l9eVar.x(j) + " chatTo=" + l9eVar.m(E0));
                kq7 messagesController = l9eVar.getMessagesController();
                if ((messagesController.getUserConfig().p() || messagesController.r4.w0.f) && l9eVar.s() && !l9eVar.A(E0) && !l9eVar.x(j)) {
                    boolean C = l9eVar.C(E0);
                    l9eVar.x.add(Long.valueOf(E0));
                    if (l9eVar.a.indexOfKey(E0) >= 0) {
                        if (!C && l9eVar.C(E0)) {
                            e38.f(l9eVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    synchronized (l9eVar) {
                        l9eVar.b.add(Long.valueOf(E0));
                        l9eVar.e.put(Long.valueOf(E0), j);
                        if (!l.equals(l9eVar.m(E0))) {
                            l9eVar.d.put(Long.valueOf(E0), l);
                        }
                        l9eVar.a.put(E0, Boolean.TRUE);
                    }
                    l9eVar.J();
                    ArrayList arrayList = (ArrayList) l9eVar.n.X.f(E0);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            vh7 vh7Var2 = (vh7) obj2;
                            if (vh7Var2 != null && l9eVar.a(vh7Var2.k) && vh7Var2.u6(false)) {
                                e38.f(l9eVar.currentAccount).k(2, 0);
                            }
                        }
                    }
                    e38.f(l9eVar.currentAccount).k(134, Long.valueOf(E0), Boolean.TRUE);
                }
            }
        }
    }

    public final void B1() {
        int i = 0;
        u08 u08Var = this.b[0];
        while (true) {
            t08 t08Var = u08Var.h;
            if (t08Var != null && i < t08Var.getChildCount()) {
                View childAt = u08Var.h.getChildAt(i);
                if (childAt instanceof qh4) {
                    qh4 qh4Var = (qh4) childAt;
                    if (qh4Var.getMessage() != null) {
                        u08Var.g.add(M1(qh4Var.getMessage().k));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void C0() {
        u08[] u08VarArr;
        int i = this.w;
        int i2 = pxa.S0;
        if (i != i2) {
            this.w = i2;
            for (u08 u08Var : this.b) {
                t08 t08Var = u08Var.h;
                if (t08Var != null) {
                    t08Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < u08Var.h.getChildCount(); i3++) {
                        View childAt = u08Var.h.getChildAt(i3);
                        if (childAt instanceof qh4) {
                            qh4 qh4Var = (qh4) childAt;
                            if (qh4Var.J0 != pxa.S0) {
                                vh7 vh7Var = qh4Var.U;
                                if (vh7Var != null) {
                                    qh4Var.x(vh7Var, qh4Var.V);
                                } else {
                                    qh4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void C1() {
        if (!this.h) {
            D1();
            v08 v08Var = this.Y;
            if (!v08Var.b()) {
                Iterator it = this.Z.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    v08 v08Var2 = (v08) it.next();
                    if (v08Var2.b()) {
                        z = true;
                    } else if (v08Var2.b == v08Var.b) {
                        it.remove();
                    }
                }
                for (v08 v08Var3 : this.a0.values()) {
                    z |= v08Var3.b();
                }
                if (!z) {
                    Arrays.fill(this.b0, (Object) null);
                    u08[] u08VarArr = this.b;
                    for (u08 u08Var : u08VarArr) {
                        t08 t08Var = u08Var.h;
                        if (g19.B(t08Var)) {
                            int i = t08.G3;
                            t08Var.U1();
                        }
                    }
                    for (int i2 = 0; i2 < u08VarArr.length; i2++) {
                        J1(i2);
                        H1(i2);
                    }
                }
            }
        }
    }

    public final void D0(int i) {
        u08 u08Var = this.b[i];
        u08Var.a.clear();
        u08Var.b.clear();
        u08Var.c.clear();
        u08Var.d.clear();
        u08Var.e.clear();
        u08Var.g.clear();
        u08Var.q = null;
        u08Var.s = Utilities.b.nextInt(3);
        u08Var.I = null;
        u08Var.v = false;
        u08Var.L.clear();
        a18 o0 = o0(i);
        if (o0 != null) {
            o0.d.clear();
        }
    }

    public final void D1() {
        int i = 0;
        while (true) {
            u08[] u08VarArr = this.b;
            if (i < u08VarArr.length) {
                t08 t08Var = u08VarArr[i].h;
                if (t08Var != null) {
                    for (int i2 = 0; i2 < t08Var.getChildCount(); i2++) {
                        View childAt = t08Var.getChildAt(i2);
                        if (childAt instanceof qh4) {
                            ((qh4) childAt).B();
                        } else if (childAt instanceof zg4) {
                            ((zg4) childAt).p();
                        }
                    }
                    u0(i);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final fb5 E() {
        return getBaseSimpleGlass().f();
    }

    public final void E0() {
        mp3 mp3Var = this.H;
        if (mp3Var != null && this.Q) {
            mp3Var.post(new c57(mp3Var, (byte) 24));
            this.H.r.getText().clear();
            an.x1(this.H.r);
            this.H.r.clearFocus();
            this.H.setCloseButtonVisible(false);
            Y1(false);
        }
    }

    public final void E1(int i) {
        boolean z;
        if (i != 0 && i != 1) {
            return;
        }
        u08 u08Var = this.b[i];
        if (u08Var.H) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            u08Var.A = z;
            u08Var.C = true;
            u08Var.H = false;
            j2(i, true);
            y1(i, true);
            return;
        }
        u08Var.f.clear();
        j2(i, true);
        S1(i);
    }

    public final void F0(String str) {
        if (an.g(str)) {
            x51.b0(this).i(qo6.M0(2131743643, null)).j();
        }
    }

    public final void F1(z08 z08Var) {
        a18 a18Var;
        if (!TextUtils.isEmpty(z08Var.f) && getParentActivity() != null) {
            a18[] a18VarArr = this.y0;
            int length = a18VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    a18Var = a18VarArr[i];
                    if (a18Var != null && (a18Var.d.contains(z08Var) || a18Var.c.contains(z08Var))) {
                        break;
                    }
                    i++;
                } else {
                    a18Var = null;
                    break;
                }
            }
            if (a18Var != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = z08Var.b.random_id;
                tLMethod.media = false;
                ConnectionsManager.getInstance(a18Var.a).sendRequest(tLMethod, null);
            }
            g31.t(getParentActivity(), Uri.parse(z08Var.f), true, false, false, null, null, false, getMessagesController().r4.R2.f, false, false);
        }
    }

    public final FrameLayout G0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(an.M(24.0f), an.M(24.0f), an.M(24.0f), an.M(24.0f));
        frameLayout.addView(linearLayout, tzg.e(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        linearLayout.addView(vg0Var, tzg.r(130, 130, 1));
        q57.e0(this.currentAccount).g2(vg0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747878;
        } else if (i == 2) {
            i2 = 2131747879;
        } else {
            i2 = 2131747880;
        }
        textView.setText(qo6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, getResourceProvider());
        textView.setGravity(17);
        TextView l = de9.l(linearLayout, textView, tzg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747881;
        } else if (i == 2) {
            i3 = 2131747882;
        } else {
            i3 = 2131747883;
        }
        l.setText(qo6.M0(i3, null));
        l.setTextSize(14.0f);
        qsd.X(l, ord.s6, getResourceProvider());
        l.setGravity(17);
        linearLayout.addView(l, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void G1() {
        u08 u08Var = this.b[0];
        if (u08Var.E && !u08Var.y && X0(u08Var)) {
            long max = Math.max(0L, System.currentTimeMillis() - this.i0);
            if (max >= 600000) {
                if (max < 3600000) {
                    u08Var.H = true;
                    j2(0, true);
                    return;
                }
                D0(0);
                u08Var.u = false;
                u08Var.w = false;
                u08Var.H = false;
                u08Var.A = true;
                u08Var.B = u08Var.t;
                this.b0[0] = null;
                t08 t08Var = u08Var.h;
                if (t08Var != null) {
                    t08Var.I0();
                    u08Var.h.j3.O(false);
                    u08Var.h.B0(0);
                }
                m2();
                j2(0, false);
                h2(true);
                z0(0);
                P1(0);
                y1(0, false);
            }
        }
    }

    public final zk2 H0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624332, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131745362, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(an.o());
        qsd.X(textView, ord.A6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(qo6.M0(2131745369, null));
        textView2.setTextSize(14.0f);
        qsd.X(textView2, ord.s6, getResourceProvider());
        textView2.setGravity(17);
        zk2 zk2Var = new zk2(context, textView, textView2, imageView);
        zk2Var.setOrientation(1);
        zk2Var.setGravity(17);
        zk2Var.setPadding(an.M(24.0f), an.M(12.0f), an.M(24.0f), an.M(12.0f));
        zk2Var.addView((View) imageView, tzg.t(130, 130, 1, 0, 0, 0, 16));
        zk2Var.addView(textView, tzg.o(-1, -2));
        zk2Var.addView(textView2, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return zk2Var;
    }

    public final void H1(int i) {
        t08 t08Var;
        int height;
        Iterator it;
        float size;
        z08 z08Var;
        int i2;
        z08 z08Var2;
        int indexOf;
        int i3;
        a18 a18Var;
        int i4;
        View view;
        Integer num;
        float f;
        a18 o0 = o0(i);
        u08 u08Var = this.b[i];
        if (o0 != null) {
            ArrayList arrayList = o0.d;
            ArrayList arrayList2 = o0.c;
            if (!this.h) {
                t08 t08Var2 = u08Var.h;
                HashMap hashMap = u08Var.L;
                if (t08Var2 != null && u08Var.u) {
                    if ((!u08Var.t || !u08Var.y) && !u08Var.w && !c1() && (height = (t08Var = u08Var.h).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < t08Var.getChildCount(); i5++) {
                            View childAt = t08Var.getChildAt(i5);
                            if (childAt instanceof qh4) {
                                qh4 qh4Var = (qh4) childAt;
                                if (qh4Var.getMessage() != null) {
                                    String M1 = M1(qh4Var.getMessage().k);
                                    hashMap2.put(M1, childAt);
                                    hashMap.put(M1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = u08Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof vh7) {
                                arrayList3.add(M1(((vh7) obj).k));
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
                                z08Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    z08Var2 = null;
                                } else {
                                    z08Var2 = (z08) w50.g(i7, arrayList);
                                }
                                if (z08Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(z08Var2.i);
                                }
                                if (z08Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = o0.f;
                                } else {
                                    i2 = i7;
                                    i3 = o0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (z08Var2 != null && u08Var.v) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (true) {
                                    a18Var = o0;
                                    if (i11 >= size4) {
                                        break;
                                    }
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && z08Var2 != null) {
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
                                    if (i11 >= i10 && (z08Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                    o0 = a18Var;
                                }
                                i11 = -1;
                                if (i11 < 0 && z08Var2 == null && u08Var.v) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                z08 z08Var3 = (z08) arrayList2.remove(0);
                                z08Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(z08Var3);
                                i7 = i2;
                                i9 = i7;
                                o0 = a18Var;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                g2(u08Var);
                            }
                            if (!arrayList.isEmpty()) {
                                z08Var = (z08) w50.g(i2, arrayList);
                            }
                            z08 z08Var4 = z08Var;
                            if (arrayList2.isEmpty()) {
                                if (z08Var4 == null || (arrayList3.indexOf(z08Var4.i) <= i8 && !u08Var.v)) {
                                    P1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final t08 I0(Context context, int i) {
        u08 u08Var = this.b[i];
        t08 t08Var = new t08(this, context, i, new e(this, i, u08Var, context, (byte) 7), new wg(this, i, u08Var, (byte) 10), new qi(this, i, (byte) 17));
        t08Var.setClipToPadding(false);
        t08Var.setPadding(0, R0(), 0, S0(i));
        t08Var.l(new p08(this, i, t08Var, u08Var));
        this.glassEngine.b(t08Var);
        return t08Var;
    }

    @Override
    public final void J() {
        C0();
        zt1 zt1Var = this.x;
        if (zt1Var != null) {
            A1(zt1Var.getCurrentPosition());
        }
    }

    public final void J0(Context context, int i) {
        u08 u08Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        w08 w08Var = new w08(context);
        go0 go0Var = this.J0;
        if (go0Var == null) {
            bb5 bb5Var = new bb5();
            this.a = bb5Var;
            bb5Var.a(getThemedColor(ord.X5));
            go0 go0Var2 = new go0(bb5Var, bb5Var, bb5Var);
            this.J0 = go0Var2;
            go0Var = go0Var2;
        }
        eo0 c = go0Var.c(w08Var, new xn0(ord.X5, this.resourceProvider), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        w08Var.setBackground(c);
        w08Var.setPadding(an.M(11.0f), an.M(11.0f), an.M(11.0f), an.M(11.0f));
        m6h.b(w08Var, 0.02f, 1.2f);
        int i2 = ord.Bi;
        int themedColor = getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        int M = an.M(19.0f);
        int themedColor2 = getThemedColor(ord.xi);
        int q1 = ord.q1(0.18f, getThemedColor(i2));
        linearLayout.setBackground(ord.h0(M, M, M, M, themedColor2, q1, q1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232461);
        imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, tzg.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(qo6.M0(2131747865, null));
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 5, 0, 0, 0));
        w08Var.addView(linearLayout, tzg.e(-2, -1, 17));
        w08Var.setOnClickListener(new v0(this, i, (byte) 14));
        w08Var.setVisibility(4);
        w08Var.setAlpha(0.0f);
        frameLayout.addView(w08Var, tzg.e(-2, -1, 17));
        u08Var.k = frameLayout;
        u08Var.l = w08Var;
        u08Var.m = linearLayout;
        u08Var.n = imageView;
        u08Var.o = textView;
        u08Var.p = Boolean.FALSE;
    }

    public final void J1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.J1(int):void");
    }

    public final void K0(String str) {
        int i;
        HashSet g = p18.g(this.currentAccount);
        if (g == null) {
            g = new HashSet();
        }
        if (g.add(str)) {
            p18.o(this.currentAccount, g);
            p18.k(this.currentAccount, null);
        }
        v0();
        boolean[] zArr = new boolean[1];
        String G0 = a8e.G0(str, zArr, null);
        if (zArr[0]) {
            i = 2131754349;
        } else {
            i = 2131754348;
        }
        x51.b0(this).K(2131624122, a8e.A0(an.X2(qo6.a0(null, null, i, G0))), qo6.M0(2131745051, null), new yz7(this, (byte) 13)).j();
    }

    public final void K1(rx1 rx1Var, int i, vh7 vh7Var) {
        qi4 M0 = M0(i, vh7Var, "open_post", null);
        oi4 oi4Var = M0.f;
        if (oi4Var != null) {
            rx1Var.Rb = new k11(oi4Var, new int[]{M0.d}, vh7Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        rx1Var.Sb = M0;
    }

    public final String L0(int i, vh7 vh7Var) {
        String j;
        if (i == 0 && vh7Var != null && e28.f(this.currentAccount)) {
            TLRPC.Message message = vh7Var.k;
            e28 e28Var = this.u0;
            if (e28Var.k(message) != 0 && (j = e28Var.j(vh7Var.k)) != null && !"?".equals(j) && a8e.G0(j, null, null) != null) {
                return j;
            }
        }
        return null;
    }

    public final c8 L1(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, boolean z2, int i, String str, Runnable runnable) {
        c8 c8Var = new c8(0, this.resourceProvider, getParentActivity(), z, z2);
        c8Var.k(str, i, null);
        c8Var.setMinimumWidth(160);
        c8Var.setOnClickListener(new j46(this, runnable, (byte) 15));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        return c8Var;
    }

    public final qi4 M0(int i, vh7 vh7Var, String str, String str2) {
        long j;
        int i1;
        String str3;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-vh7.E0(vh7Var.k)));
        long E0 = vh7.E0(vh7Var.k);
        if (O0 != null && !O0.min) {
            j = O0.access_hash;
        } else {
            j = 0;
        }
        u08[] u08VarArr = this.b;
        Integer num = (Integer) u08VarArr[i].e.get(M1(vh7Var.k));
        if (num != null) {
            i1 = num.intValue();
        } else {
            i1 = vh7Var.i1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new qi4(E0, j, i1, str, str2, str3, (oi4) u08VarArr[i].d.get(M1(vh7Var.k)), ni4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout N0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(an.M(220.0f));
        linearLayout.setMinimumHeight(an.M(64.0f));
        int themedColor = getThemedColor(ord.z8);
        int themedColor2 = getThemedColor(ord.y8);
        int themedColor3 = getThemedColor(ord.C5);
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
                i2 = 2131232337;
            } else {
                i2 = 2131232336;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, tzg.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747870;
            } else {
                i3 = 2131747863;
            }
            textView.setText(qo6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, tzg.t(-2, -2, 1, 0, 3, 0, 0));
            float M = an.M(i);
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
            linearLayout2.setOnClickListener(new x03(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, tzg.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void O0() {
        boolean z;
        if (kq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false)) {
            return;
        }
        kq7.w1(this.currentAccount).d4.edit().putBoolean("news_pinch_done", true).apply();
        this.C0 = true;
        if (this.Y.b > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.D0 = z;
        u08[] u08VarArr = this.b;
        g2(u08VarArr[0]);
        g2(u08VarArr[1]);
    }

    public final void O1(qi4 qi4Var) {
        this.e0.b();
        String i = ni4.i(this.currentAccount);
        if (i != null) {
            ni4.e.postRunnable(new hi4(i, qi4Var, (byte) 0));
        }
    }

    public final int P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.P0():int");
    }

    public final void P1(int i) {
        a18 o0 = o0(i);
        if (o0 != null && !this.h) {
            int i2 = this.classGuid;
            xz7 xz7Var = new xz7(this, i, (byte) 1);
            if (!o0.g && !o0.h && o0.c.isEmpty()) {
                o0.g = true;
                ?? tLMethod = new TLMethod();
                tLMethod.for_you = o0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tLMethod, new oc((byte) 0), new en7(o0, xz7Var, (byte) 4));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final void Q0(int i, vh7 vh7Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-vh7.E0(vh7Var.k)));
        if (TextUtils.isEmpty(yg2.K(O0, false))) {
            sb = null;
        } else {
            String K = yg2.K(getMessagesController().O0(Long.valueOf(-vh7.E0(vh7Var.k))), false);
            String k = w50.k(new StringBuilder("https://"), getMessagesController().S2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = g19.p(k, K, "/");
                p.append(vh7Var.i1());
                sb = p.toString();
            } else {
                StringBuilder l = w50.l(k, "c/");
                l.append(-vh7.E0(vh7Var.k));
                l.append("/");
                l.append(vh7Var.i1());
                sb = l.toString();
            }
        }
        bxa bxaVar = new bxa(getParentActivity(), arrayList, null, yg2.V(O0), sb, false, this.resourceProvider);
        bxaVar.m2 = new jr(this, i, vh7Var, (byte) 11);
        showDialog(bxaVar);
    }

    public final void Q1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        u08 u08Var = this.b[i];
        at7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = u08Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof vh7) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                vh7 vh7Var = (vh7) obj;
                ArrayList arrayList3 = (ArrayList) u08Var.c.get(vh7Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        vh7 vh7Var2 = (vh7) obj2;
                        if (vh7Var2 != null && (message = vh7Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = vh7Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        h3c h3cVar = u08Var.I;
        h3c h3cVar2 = u08Var.J;
        messagesStorage.getClass();
        messagesStorage.a.b(new tk7(messagesStorage, i, new ArrayList(arrayList), h3cVar, h3cVar2, (byte) 23));
    }

    public final int R0() {
        int i;
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (n4bVar.getOccupyStatusBar()) {
            i = an.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void R1() {
        int U;
        if (this.i0 == 0) {
            return;
        }
        int i = 0;
        t08 t08Var = this.b[0].h;
        String str = null;
        if (t08Var != null && t08Var.canScrollVertically(-1)) {
            int i2 = Integer.MAX_VALUE;
            String str2 = null;
            int i3 = 0;
            while (i < t08Var.getChildCount()) {
                View childAt = t08Var.getChildAt(i);
                if (childAt instanceof qh4) {
                    qh4 qh4Var = (qh4) childAt;
                    if (qh4Var.getMessage() != null && (U = RecyclerView.U(childAt)) >= 0 && U < i2 && childAt.getBottom() > t08Var.getPaddingTop()) {
                        str2 = M1(qh4Var.getMessage().k);
                        i3 = childAt.getTop() - t08Var.getPaddingTop();
                        i2 = U;
                    }
                }
                i++;
            }
            i = i3;
            str = str2;
        }
        kq7.w1(this.currentAccount).d4.edit().putLong("news_for_you_viewed", this.i0).putString("news_for_you_post", str).putInt("news_for_you_offset", i).apply();
    }

    public final int S0(int i) {
        int i2;
        int i3 = this.K;
        if (P0() != 0) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = an.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.S);
        }
        return M;
    }

    public final void S1(int i) {
        u08 u08Var;
        t08 t08Var;
        if (i >= 0) {
            u08[] u08VarArr = this.b;
            if (i < u08VarArr.length && (t08Var = (u08Var = u08VarArr[i]).h) != null) {
                if (t08Var.i3.K0() < 2) {
                    u08Var.h.E0(0);
                    return;
                }
                this.b0[i] = null;
                j97 j97Var = u08Var.i;
                if (j97Var == null) {
                    t08 t08Var2 = u08Var.h;
                    j97Var = new j97(t08Var2, t08Var2.i3);
                    u08Var.i = j97Var;
                    j97Var.h = new vz7(this);
                    j97Var.i = new z24(this, (byte) 1);
                }
                j97Var.e(1);
                u08Var.i.d(0, 0, false, false);
            }
        }
    }

    public final float T0(int i) {
        float U1 = U1(i);
        int R0 = R0() - an.M(9.0f);
        return Math.max(R0(), ((an.M(48.0f) + R0) - an.M(4.0f)) - U1);
    }

    public final void T1(String str) {
        boolean z;
        if (!str.equals(this.U)) {
            this.U = str;
            u08[] u08VarArr = this.b;
            u08 u08Var = u08VarArr[2];
            yz7 yz7Var = this.V;
            if (yz7Var != null) {
                an.r(yz7Var);
            }
            this.V = null;
            u08Var.a.clear();
            u08Var.b.clear();
            u08Var.c.clear();
            u08Var.d.clear();
            z0(2);
            u08Var.e.clear();
            u08Var.q = null;
            u08Var.u = false;
            u08Var.w = false;
            u08Var.v = false;
            u08Var.x = false;
            g2(u08Var);
            if (this.Q && !TextUtils.isEmpty(this.U)) {
                z = true;
            } else {
                z = false;
            }
            if (this.R != z) {
                this.R = z;
                t08 t08Var = u08VarArr[2].h;
                r0(this.x, !z);
                r0(t08Var, z);
                if (z) {
                    t08Var.B0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new b08(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            yz7 yz7Var2 = new yz7(this, (byte) 1);
            this.V = yz7Var2;
            an.i3(yz7Var2, 500L);
        }
    }

    public final int U0() {
        int i;
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null && n4bVar.getOccupyStatusBar()) {
            i = an.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - an.M(48.0f)) / 2) + i;
    }

    public final float U1(int i) {
        t08 t08Var;
        View m;
        int M = an.M(48.0f);
        if (i < 0 || i >= 2 || (t08Var = this.b[i].h) == null || t08Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (t08Var.i3.K0() > 0 || (m = t08Var.i3.m(0)) == null || (t08Var.Z1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, t08Var.getPaddingTop() - m.getY()));
    }

    @Override
    public final void V() {
        int i = this.T;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final void V0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void V1(int i, vh7 vh7Var, boolean z) {
        if (z) {
            O1(M0(i, vh7Var, "feed.likePost", null));
            sw2.v(null, 2131747869, x51.b0(this), 2131624127, 36);
            return;
        }
        vq7 vq7Var = new vq7(new WeakReference(this), new int[]{2}, (byte) 23);
        this.e0.b();
        int i2 = this.currentAccount;
        qi4 M0 = M0(i, vh7Var, "feed.dislikePost", null);
        String i3 = ni4.i(i2);
        if (i3 != null) {
            ni4.e.postRunnable(new p33(M0, vq7Var, i3));
        }
        p18.m(this.currentAccount, -vh7.E0(vh7Var.k), new ee5(this, vq7Var, (byte) 15), true);
        u08 u08Var = this.b[i];
        if (u08Var.a.remove(vh7Var)) {
            u08Var.c.remove(vh7Var);
            g2(u08Var);
        }
        sw2.v(null, 2131747862, x51.b0(this), 2131624126, 36);
    }

    public final void W1(boolean z, boolean z2) {
        u08[] u08VarArr;
        float f;
        if (this.X != z) {
            this.X = z;
            Arrays.fill(this.H0, -1);
            i2(true);
            kq7.g1().edit().putBoolean("news_expanded", z).apply();
            V0();
            int i = 0;
            while (true) {
                u08VarArr = this.b;
                if (i >= u08VarArr.length) {
                    break;
                }
                q08[] q08VarArr = this.b0;
                if (!z2) {
                    q08VarArr[i] = A0(i);
                } else {
                    q08 q08Var = q08VarArr[i];
                    if (q08Var != null) {
                        q08Var.d = false;
                    }
                }
                i++;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            for (v08 v08Var : this.Z.values()) {
                v08Var.a(f);
            }
            this.Y.a(f);
            if (!kq7.w1(this.currentAccount).d4.getBoolean("news_pinch_done", false) && !this.C0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    g2(u08VarArr[i2]);
                }
            }
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    public final void X1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof lw6) {
                    ((lw6) eVar).I.a(z, true);
                }
            }
        }
    }

    public final jo0 Y0(boolean z) {
        float f;
        float f2;
        jo0 jo0Var = new jo0(this.resourceProvider);
        jo0Var.e = new bt7((byte) 5);
        jo0Var.f(285212672, 117440511);
        jo0Var.e(536870912, 301989887);
        jo0Var.d(536870912, 83886079);
        if (z) {
            f = 1.75f;
        } else {
            f = 2.667f;
        }
        float O = an.O(f);
        if (z) {
            f2 = 0.6f;
        } else {
            f2 = 0.85f;
        }
        float O2 = an.O(f2);
        jo0Var.n = O;
        jo0Var.r = O2;
        float O3 = an.O(0.4f);
        float O4 = an.O(0.4f);
        jo0Var.f = O3;
        jo0Var.h = O4;
        return jo0Var;
    }

    public final void Y1(boolean z) {
        float f;
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (!z) {
            T1("");
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.I;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new b08(this, (byte) 0));
        this.J.setDuration(350L);
        this.J.setInterpolator(d93.h);
        this.J.start();
        j2(0, true);
        j2(1, true);
        h2(true);
    }

    public final void Z1(zg4 zg4Var) {
        int i;
        boolean z;
        final z08 ad = zg4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final y66 L = y66.L(this, zg4Var);
                y66 M = L.M();
                c8 c8Var = null;
                M.b(2131232072, qo6.M0(2131753710, null), new sq1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = g31.x(parse, null, null, g31.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232219, str2, new Runnable(this) {
                        public final y08 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            z08 z08Var = ad;
                            y66 y66Var = L;
                            y08 y08Var = this.b;
                            switch (b) {
                                case 0:
                                    y66Var.v();
                                    y08Var.F1(z08Var);
                                    return;
                                default:
                                    y08Var.s1(y66Var, z08Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof c8) {
                        c8 c8Var2 = (c8) C;
                        c8Var2.setMultiline(false);
                        zn textView = c8Var2.getTextView();
                        textView.setMaxWidth(an.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new u0(this, ad, (byte) 5));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232103, str3, new h08(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232200, str4, new h08(this, ad, (byte) 1), false);
                }
                L.b(2131232103, qo6.M0(2131744701, null), new s30(L, M, (byte) 6), false);
                L.k();
                L.b(2131232118, qo6.M0(2131751690, null), new h08(this, ad, (byte) 2), false);
                L.b(2131232200, qo6.M0(2131754939, null), new yz7(this, (byte) 5), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232083, qo6.M0(2131745792, null), new Runnable(this) {
                        public final y08 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            z08 z08Var = ad;
                            y66 y66Var = L;
                            y08 y08Var = this.b;
                            switch (b) {
                                case 0:
                                    y66Var.v();
                                    y08Var.F1(z08Var);
                                    return;
                                default:
                                    y08Var.s1(y66Var, z08Var);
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
                int M2 = an.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = an.M(16.0f) + an.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int R0 = R0() + iArr[1];
                int M4 = an.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.K;
                int width = zg4Var.getWidth();
                float f = width;
                float y = qz6.y((((this.fragmentView.getRootView().getHeight() - R0) - M4) - M3) - an.M(16.0f), zg4Var.getHeight(), (width - an.M(16.0f)) / f, 0.3f);
                float M5 = an.M(22.0f) / y;
                V0();
                L.Z(new r08(M5, y, getThemedColor(ord.X5)));
                L.y = true;
                L.z = true;
                L.D = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.S = true;
                L.b0 = y;
                L.a0 = true;
                L.W = R0;
                L.X = M4;
                L.o0 = true;
                L.g0 = true;
                L.T = (byte) 3;
                L.d0(((1.0f - y) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    public final void a1() {
        wb wbVar = this.I0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            this.I0.setVisibility(8);
            this.I0.setBackground(null);
            X1(true);
        }
    }

    public final void a2() {
        n4b n4bVar;
        View backButton;
        int i;
        t08 t08Var;
        if (!this.h && (this.fragmentView instanceof FrameLayout) && (n4bVar = this.simpleActionBar) != null && (backButton = n4bVar.getBackButton()) != null && backButton.getVisibility() == 0 && backButton.isAttachedToWindow()) {
            ns5 ns5Var = this.F0;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            ns5 ns5Var2 = new ns5(getParentActivity(), 1);
            ns5Var2.r(true);
            ns5Var2.d = 3500L;
            ns5Var2.a0 = true;
            ns5Var2.e = true;
            ns5Var2.s(12.0f);
            ns5Var2.o(11.0f, 7.15f, 11.0f, 6.85f);
            ns5Var2.x(14.0f);
            ns5Var2.j1 = an.O(16.0f);
            ns5Var2.H = an.O(7.0f);
            ns5Var2.I = an.O(6.0f);
            ns5Var2.k1 = an.O(2.5f);
            ns5Var2.l1 = an.O(4.0f);
            this.F0 = ns5Var2;
            ns5Var2.setPadding(Math.round(this.simpleActionBar.getLeft() + backButton.getLeft()), 0, an.M(8.0f), 0);
            zt1 zt1Var = this.x;
            if (zt1Var != null) {
                i = zt1Var.getCurrentPosition();
            } else {
                i = 0;
            }
            u08 u08Var = this.b[i];
            if (Build.VERSION.SDK_INT >= 31 && (t08Var = u08Var.h) != null) {
                ns5Var2.Y0 = t08Var;
                ns5Var2.invalidate();
            } else {
                ns5Var2.l(getBaseSimpleGlass().c, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131747847, null));
            spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append('\n').append((CharSequence) qo6.M0(2131747846, null));
            ns5Var2.v(spannableStringBuilder);
            ns5Var2.u0 = new vq7(this, ns5Var2, (byte) 21);
            ((FrameLayout) this.fragmentView).addView(ns5Var2, tzg.e(-1, 150, 55));
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            backButton.getLocationInWindow(iArr);
            this.fragmentView.getLocationInWindow(iArr2);
            float scaleX = ((backButton.getScaleX() * backButton.getWidth()) / 2.0f) + (iArr[0] - iArr2[0]);
            float height = backButton.getHeight() + (iArr[1] - iArr2[1]);
            ns5Var2.q(0.0f, scaleX - ns5Var2.getPaddingLeft());
            ns5Var2.setTranslationY((height - an.O(1.67f)) + an.M(4.0f));
            ns5Var2.y();
        }
    }

    public final boolean b1(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.U)) {
            u08 u08Var = this.b[i];
            if ((i == 2 || u08Var.E) && u08Var.a.isEmpty()) {
                if (i == 2 || !u08Var.y) {
                    if (u08Var.t || !u08Var.u) {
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

    public final int b2() {
        byte b = this.n0;
        if (b != 0) {
            return b;
        }
        if (!kq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false) && p18.b(this.currentAccount) > 0) {
            return 1;
        }
        if (kq7.w1(this.currentAccount).d4.getBoolean("news_src_folders_answered", false) || p18.d(this.currentAccount).isEmpty()) {
            return 0;
        }
        return 2;
    }

    public final boolean c1() {
        if (!this.Y.b()) {
            for (v08 v08Var : this.Z.values()) {
                if (v08Var.b()) {
                    return true;
                }
            }
            for (v08 v08Var2 : this.a0.values()) {
                if (v08Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final HashSet c2() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.b[1].a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof vh7) {
                long E0 = vh7.E0(((vh7) obj).k);
                if (hashSet2.add(Long.valueOf(E0)) && p18.h(this.currentAccount, E0)) {
                    hashSet.add(Long.valueOf(E0));
                }
            }
        }
        return hashSet;
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.R = false;
        this.Q = false;
        this.U = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 11));
        t4b E = this.simpleActionBar.E();
        this.W = E;
        if (this.X) {
            i = 2131232465;
        } else {
            i = 2131232467;
        }
        this.P = E.a(1, i);
        i2(false);
        this.simpleActionBar.setBackButtonImage(2131232466);
        this.simpleActionBar.setBackButtonContentDescription(qo6.M0(2131747857, null));
        FrameLayout af6Var = new af6((byte) 5, context, this);
        vz7 vz7Var = new vz7(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(af6Var, vz7Var);
        int i2 = ord.X5;
        qsd.h(i2, getResourceProvider(), af6Var);
        this.fragmentView = af6Var;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        zt1 zt1Var = new zt1((byte) 4, context, this);
        this.x = zt1Var;
        zt1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new wp0((byte) 3, context, this));
        af6Var.addView(this.x, tzg.e(-1, -1, 119));
        u08[] u08VarArr = this.b;
        u08VarArr[2].h = I0(context, 2);
        u08VarArr[2].h.setAlpha(0.0f);
        u08VarArr[2].h.setVisibility(8);
        af6Var.addView(u08VarArr[2].h, tzg.c(-1.0f, -1));
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        zt1 zt1Var2 = this.x;
        n4b n4bVar = this.simpleActionBar;
        krd krdVar = this.resourceProvider;
        baseSimpleGlass.n = af6Var;
        baseSimpleGlass.o = zt1Var2;
        baseSimpleGlass.a.c(zt1Var2);
        baseSimpleGlass.l(af6Var, n4bVar, krdVar);
        this.simpleActionBar.setButtonsGlassColorProvider(Y0(false));
        getBaseSimpleGlass().p = new vi0(this, af6Var, (byte) 7);
        getBaseSimpleGlass().o = null;
        o08 o08Var = new o08(this, context);
        this.O = o08Var;
        o08Var.setImportantForAccessibility(2);
        af6Var.addView(this.O, af6Var.indexOfChild(this.simpleActionBar), tzg.e(-1, 0, 48));
        mp3 mp3Var = new mp3(context, this.resourceProvider, (byte) 1);
        mp3Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        mp3Var.setPivotX(0.0f);
        mp3Var.setPivotY(0.0f);
        String M0 = qo6.M0(2131745398, null);
        n7 n7Var = mp3Var.r;
        n7Var.setHint(M0);
        n7Var.setContentDescription(qo6.M0(2131745398, null));
        eo0 c = getBaseSimpleGlass().c.c(mp3Var, null, false);
        c.q(Y0(false));
        mp3Var.setupBlurredBackground(c);
        mp3Var.setBlurredBackgroundVisibility(0.0f);
        n7Var.setOnFocusChangeListener(new lv0(this, (byte) 15));
        mp3Var.setCloseButtonOnClickListener(new yz7(this, (byte) 0));
        mp3Var.setCloseButtonHideDuration(80L);
        n7Var.addTextChangedListener(new is6(this, (byte) 6));
        this.H = mp3Var;
        af6Var.addView(mp3Var, af6Var.indexOfChild(this.O), tzg.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? so4Var = new so4(context, this.resourceProvider);
        eo0 c2 = getBaseSimpleGlass().c.c(so4Var, null, false);
        c2.q(Y0(true));
        c2.s(an.M(18.0f));
        c2.r(an.M(6.666f));
        so4Var.setBlurredBackground(c2);
        so4Var.setPadding(0, an.M(7.0f), 0, an.M(7.0f));
        so4Var.setDelegate(new zo4(this, (byte) 22));
        so4Var.a(0, 0, qo6.M0(2131747872, null));
        so4Var.a(1, 1, qo6.M0(2131754355, null));
        so4Var.J.setItemAnimator(null);
        so4Var.M.f();
        so4Var.j(1.0f, 0);
        this.y = so4Var;
        this.simpleActionBar.addView((View) so4Var, tzg.e(-2, -2, 1));
        go0 go0Var = this.J0;
        if (go0Var == null) {
            bb5 bb5Var = new bb5();
            this.a = bb5Var;
            bb5Var.a(getThemedColor(i2));
            go0 go0Var2 = new go0(bb5Var, bb5Var, bb5Var);
            this.J0 = go0Var2;
            go0Var = go0Var2;
        }
        k79 k79Var = new k79(context);
        this.L = k79Var;
        eo0 c3 = go0Var.c(k79Var, new xn0(i2, this.resourceProvider), false);
        c3.r(an.M(8.0f));
        c3.s(an.M(22.0f));
        this.L.setBackground(c3);
        m6h.b(this.L, 0.02f, 1.2f);
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.M = z71Var;
        z71Var.setUseWrapContent(true);
        this.M.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        this.M.setRoundRadius(19);
        this.M.i(qo6.M0(2131747858, null), false, true);
        this.M.setShowZero(true);
        this.M.setStateListAnimator(null);
        this.L.addView(this.M, tzg.e(-2, -1, 17));
        this.L.setOnClickListener(new wz7(this, (byte) 0));
        af6Var.addView(this.L, tzg.e(-2, 60, 81));
        this.N = null;
        h2(false);
        x1();
        setBulletinDelegate(new i00(this, (byte) 15));
        int currentPosition = this.x.getCurrentPosition();
        int i3 = this.k0;
        if (currentPosition != i3) {
            this.l0 = true;
            this.x.setPosition(i3);
            this.l0 = false;
        }
        return af6Var;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        int[] iArr;
        if (!f1(z)) {
            u08[] u08VarArr = this.b;
            int length = u08VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    t08 t08Var = u08VarArr[i].h;
                    if (g19.B(t08Var) && t08Var.x3) {
                        break;
                    }
                    i++;
                } else if (motionEvent.getPointerCount() <= 1) {
                    if (!this.R) {
                        zt1 zt1Var = this.x;
                        if (zt1Var != null && !zt1Var.r()) {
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

    public final void d2(int i) {
        t08 t08Var;
        if (!this.h && !this.Q && i == 1) {
            zt1 zt1Var = this.x;
            if (zt1Var == null || zt1Var.getCurrentPosition() == i) {
                u08 u08Var = this.b[i];
                HashSet hashSet = u08Var.f;
                if (!hashSet.isEmpty() && (t08Var = u08Var.h) != null && t08Var.getChildCount() != 0) {
                    t08 t08Var2 = u08Var.h;
                    int round = Math.round(T0(i));
                    int height = t08Var2.getHeight() - t08Var2.getPaddingBottom();
                    View m = t08Var2.i3.m(0);
                    if (m == null || m.getTop() < round - an.M(1.0f)) {
                        int i2 = -1;
                        if (t08Var2.canScrollVertically(-1)) {
                            for (int i3 = 0; i3 < t08Var2.getChildCount(); i3++) {
                                View childAt = t08Var2.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                if (U >= 0 && childAt.getTop() >= round - an.M(1.0f) && childAt.getBottom() <= an.M(1.0f) + height && (i2 < 0 || U < i2)) {
                                    i2 = U;
                                }
                            }
                            if (i2 >= 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < i2; i4++) {
                                    lce G = t08Var2.j3.G(i4);
                                    if (G != null) {
                                        Object obj = G.H;
                                        if (obj instanceof vh7) {
                                            String M1 = M1(((vh7) obj).k);
                                            if (hashSet.contains(M1)) {
                                                hashSet2.add(M1);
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

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final boolean e1(int i, vh7 vh7Var) {
        float f;
        v08 v08Var = (v08) this.Z.get(I1(i, vh7Var));
        if (v08Var != null) {
            f = v08Var.b;
        } else {
            f = this.Y.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void e2(int i) {
        u08 u08Var;
        t08 t08Var;
        e28 e28Var;
        if (i == 0 && e28.f(this.currentAccount) && (t08Var = (u08Var = this.b[i]).h) != null && t08Var.j3 != null) {
            int K02 = t08Var.i3.K0();
            int M0 = u08Var.h.i3.M0();
            if (K02 >= 0) {
                int size = u08Var.h.j3.H.size();
                while (true) {
                    e28Var = this.u0;
                    if (K02 > M0 || K02 >= size) {
                        break;
                    }
                    lce G = u08Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof vh7) {
                            TLRPC.Message message = ((vh7) obj).k;
                            int i2 = e28Var.a;
                            if (e28.d(message) && e28.f(i2) && !e28Var.l) {
                                c28.b(i2).c(new z18(e28Var, message, (byte) 1));
                            }
                        }
                    }
                    K02++;
                }
                int i3 = 0;
                for (int i4 = M0 + 1; i4 < size && i3 < 12; i4++) {
                    lce G2 = u08Var.h.j3.G(i4);
                    if (G2 != null) {
                        Object obj2 = G2.H;
                        if (obj2 instanceof vh7) {
                            TLRPC.Message message2 = ((vh7) obj2).k;
                            int i5 = e28Var.a;
                            if (e28.d(message2) && e28.f(i5) && !e28Var.l) {
                                String g = e28.g(message2);
                                if (!e28Var.c.containsKey(g) && !e28Var.d.containsKey(g)) {
                                    c28.b(i5).c(new z18(e28Var, message2, (byte) 0));
                                }
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public final boolean f1(boolean z) {
        t08 t08Var;
        u08 u08Var;
        if (qo6.a0 == z) {
            boolean z2 = this.R;
            u08[] u08VarArr = this.b;
            if (z2) {
                u08Var = u08VarArr[2];
            } else {
                zt1 zt1Var = this.x;
                if (zt1Var != null) {
                    u08Var = u08VarArr[zt1Var.getCurrentPosition()];
                } else {
                    t08Var = null;
                    if (!g19.B(t08Var) && t08Var.r3) {
                        return true;
                    }
                }
            }
            t08Var = u08Var.h;
            return !g19.B(t08Var) ? false : false;
        }
        return false;
    }

    public final void g1(t08 t08Var) {
        this.s0 = null;
        if (this.b[1].h != t08Var) {
            return;
        }
        t08Var.j3.O(false);
        t08Var.B0(0);
        t08Var.setTranslationY(an.M(12.0f));
        t08Var.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(d93.h).withEndAction(null).start();
        this.glassEngine.g();
    }

    public final void g2(u08 u08Var) {
        t08 t08Var = u08Var.h;
        if (t08Var != null) {
            t08Var.j3.O(true);
        }
        if (u08Var.h != null && e28.f(this.currentAccount)) {
            int i = 0;
            while (true) {
                u08[] u08VarArr = this.b;
                if (i < u08VarArr.length) {
                    if (u08VarArr[i] == u08Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                u08Var.h.post(new xz7(this, i, (byte) 0));
            }
        }
    }

    public final void h1(int r28, defpackage.u08 r29, android.content.Context r30, java.util.ArrayList r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.h1(int, u08, android.content.Context, java.util.ArrayList):void");
    }

    public final void h2(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.h2(boolean):void");
    }

    public final void i1(int r29, defpackage.u08 r30, defpackage.lce r31, android.view.View r32, java.lang.Float r33, java.lang.Float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.i1(int, u08, lce, android.view.View, java.lang.Float, java.lang.Float):void");
    }

    public final void i2(boolean z) {
        int i;
        qj9 qj9Var;
        u4b u4bVar = this.P;
        if (u4bVar != null) {
            if (this.X) {
                i = 2131747876;
            } else {
                i = 2131747873;
            }
            u4bVar.setContentDescription(qo6.M0(i, null));
            tj9 iconView = this.P.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.z0 == null) {
                qj9 qj9Var2 = new qj9(2131624108, an.M(24.0f), an.M(24.0f));
                qj9Var2.N(iconView);
                qj9Var2.F(true);
                qj9Var2.h = true;
                qj9Var2.G(0);
                this.z0 = qj9Var2;
                qj9 qj9Var3 = new qj9(2131624105, an.M(24.0f), an.M(24.0f));
                qj9Var3.N(iconView);
                qj9Var3.F(true);
                qj9Var3.h = true;
                qj9Var3.G(0);
                this.A0 = qj9Var3;
            }
            if (this.X) {
                qj9Var = this.A0;
            } else {
                qj9Var = this.z0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.z0.I(0);
                this.A0.I(0);
                iconView.setImageDrawable(qj9Var);
                qj9Var.start();
                return;
            }
            qj9Var.stop();
            qj9Var.J(qj9Var.e[0] - 1, false, false);
            iconView.setImageDrawable(qj9Var);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final Boolean j1(final int i, lce lceVar, View view) {
        boolean z;
        final vh7 vh7Var;
        y66 y66Var;
        final int i2;
        int width;
        int i3;
        Bundle bundle;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i4;
        boolean z2;
        int i5;
        y08 y08Var = this;
        if (view instanceof zg4) {
            y08Var.Z1((zg4) view);
            return Boolean.TRUE;
        }
        Object obj = lceVar.H;
        if ((obj instanceof vh7) && (view instanceof qh4)) {
            qh4 qh4Var = (qh4) view;
            final vh7 vh7Var2 = (vh7) obj;
            ArrayList arrayList = (ArrayList) lceVar.I;
            v08 v08Var = (v08) y08Var.Z.get(I1(i, vh7Var2));
            if (v08Var == null) {
                v08Var = y08Var.Y;
            }
            if (!v08Var.b() && y08Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(vh7Var2));
                }
                final ArrayList arrayList2 = arrayList;
                if (!y08Var.e1(i, vh7Var2)) {
                    if (y08Var.getParentActivity() != null) {
                        Point point = an.q;
                        if (point.x <= point.y) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", -vh7.E0(vh7Var2.k));
                            bundle2.putInt("message_id", vh7Var2.i1());
                            if (y08Var.getMessagesController().C(bundle2, y08Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, y08Var.resourceProvider, y08Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(y08Var.N0(12, new Runnable(y08Var) {
                                        public final y08 b;

                                        {
                                            this.b = y08Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            vh7 vh7Var3 = vh7Var2;
                                            int i6 = i;
                                            y08 y08Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    y08Var2.finishPreviewFragment();
                                                    y08Var2.V1(i6, vh7Var3, true);
                                                    return;
                                                default:
                                                    y08Var2.finishPreviewFragment();
                                                    y08Var2.V1(i6, vh7Var3, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(y08Var) {
                                        public final y08 b;

                                        {
                                            this.b = y08Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            vh7 vh7Var3 = vh7Var2;
                                            int i6 = i;
                                            y08 y08Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    y08Var2.finishPreviewFragment();
                                                    y08Var2.V1(i6, vh7Var3, true);
                                                    return;
                                                default:
                                                    y08Var2.finishPreviewFragment();
                                                    y08Var2.V1(i6, vh7Var3, false);
                                                    return;
                                            }
                                        }
                                    }), tzg.o(-1, 64));
                                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(y08Var.getParentActivity(), y08Var.resourceProvider), tzg.o(-1, 8));
                                }
                                final String L0 = y08Var.L0(i, vh7Var2);
                                if (L0 != null) {
                                    boolean z3 = !z;
                                    boolean[] zArr = new boolean[1];
                                    String G0 = a8e.G0(L0, zArr, null);
                                    if (zArr[0]) {
                                        i5 = 2131751280;
                                    } else {
                                        i5 = 2131751279;
                                    }
                                    i4 = 2131745015;
                                    bundle = bundle2;
                                    str = null;
                                    c8 L1 = L1(actionBarPopupWindow$ActionBarPopupWindowLayout2, z3, false, 2131232083, qo6.a0(null, null, i5, G0), new Runnable(y08Var) {
                                        public final y08 b;

                                        {
                                            this.b = y08Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            String str2 = L0;
                                            y08 y08Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    y08Var2.K0(str2);
                                                    return;
                                                default:
                                                    y08Var2.K0(str2);
                                                    return;
                                            }
                                        }
                                    });
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    L1.setMultiline(false);
                                } else {
                                    bundle = bundle2;
                                    str = null;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                    i4 = 2131745015;
                                }
                                if (!z && L0 == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                L1(actionBarPopupWindow$ActionBarPopupWindowLayout3, z2, true, 2131232378, qo6.M0(i4, str), new Runnable(this) {
                                    public final y08 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        switch (r5) {
                                            case 0:
                                                this.b.Q0(i, vh7Var2, arrayList2);
                                                return;
                                            default:
                                                this.b.Q0(i, vh7Var2, arrayList2);
                                                return;
                                        }
                                    }
                                });
                                V0();
                                View view2 = this.fragmentView;
                                if (view2 != null && view2.getWidth() != 0) {
                                    if (this.I0 == null) {
                                        wb wbVar = new wb((byte) 22, getParentActivity(), this);
                                        this.I0 = wbVar;
                                        wbVar.setForeground(new ColorDrawable(gr2.p(getThemedColor(ord.X5), 100)));
                                        this.I0.setImportantForAccessibility(2);
                                        this.I0.setOnClickListener(new wz7(this, (byte) 1));
                                        ((FrameLayout) this.fragmentView).addView(this.I0, tzg.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(getThemedColor(ord.X5));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    this.I0.setVisibility(8);
                                    this.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    this.I0.setBackground(new BitmapDrawable(getParentActivity().getResources(), createBitmap));
                                    this.I0.setAlpha(0.0f);
                                    this.I0.setVisibility(0);
                                    this.I0.bringToFront();
                                    X1(false);
                                }
                                B0(i, vh7Var2);
                                rx1 rx1Var = new rx1(bundle);
                                if (presentFragmentAsPreviewWithMenu(rx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout3)) {
                                    rx1Var.sa = true;
                                } else {
                                    a1();
                                }
                            }
                        }
                    }
                } else {
                    final y66 K = y66.K(y08Var, qh4Var);
                    if (z) {
                        Runnable runnable = new Runnable(y08Var) {
                            public final y08 b;

                            {
                                this.b = y08Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                vh7 vh7Var3 = vh7Var2;
                                int i6 = i;
                                y66 y66Var2 = K;
                                y08 y08Var2 = this.b;
                                y08Var2.getClass();
                                switch (b) {
                                    case 0:
                                        y66Var2.v();
                                        y08Var2.V1(i6, vh7Var3, true);
                                        return;
                                    default:
                                        y66Var2.B = true;
                                        y66Var2.v();
                                        y08Var2.V1(i6, vh7Var3, false);
                                        return;
                                }
                            }
                        };
                        y08Var = this;
                        Runnable runnable2 = new Runnable(y08Var) {
                            public final y08 b;

                            {
                                this.b = y08Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                vh7 vh7Var3 = vh7Var2;
                                int i6 = i;
                                y66 y66Var2 = K;
                                y08 y08Var2 = this.b;
                                y08Var2.getClass();
                                switch (b) {
                                    case 0:
                                        y66Var2.v();
                                        y08Var2.V1(i6, vh7Var3, true);
                                        return;
                                    default:
                                        y66Var2.B = true;
                                        y66Var2.v();
                                        y08Var2.V1(i6, vh7Var3, false);
                                        return;
                                }
                            }
                        };
                        y66Var = K;
                        i2 = i;
                        vh7Var = vh7Var2;
                        y66Var.q(y08Var.N0(22, runnable, runnable2));
                        y66Var.k();
                    } else {
                        vh7Var = vh7Var2;
                        y66Var = K;
                        i2 = i;
                    }
                    final String L02 = y08Var.L0(i2, vh7Var);
                    if (L02 != null) {
                        boolean[] zArr2 = new boolean[1];
                        String G02 = a8e.G0(L02, zArr2, null);
                        if (zArr2[0]) {
                            i3 = 2131751280;
                        } else {
                            i3 = 2131751279;
                        }
                        y66Var.b(2131232083, qo6.a0(null, null, i3, G02), new Runnable(y08Var) {
                            public final y08 b;

                            {
                                this.b = y08Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                String str2 = L02;
                                y08 y08Var2 = this.b;
                                switch (b) {
                                    case 0:
                                        y08Var2.K0(str2);
                                        return;
                                    default:
                                        y08Var2.K0(str2);
                                        return;
                                }
                            }
                        }, false);
                        y66Var.H();
                    }
                    y66Var.b(2131232378, qo6.M0(2131745015, null), new Runnable(y08Var) {
                        public final y08 b;

                        {
                            this.b = y08Var;
                        }

                        @Override
                        public final void run() {
                            switch (r5) {
                                case 0:
                                    this.b.Q0(i2, vh7Var, arrayList2);
                                    return;
                                default:
                                    this.b.Q0(i2, vh7Var, arrayList2);
                                    return;
                            }
                        }
                    }, false);
                    int[] iArr = new int[2];
                    y08Var.fragmentView.getLocationInWindow(iArr);
                    int R0 = y08Var.R0() + iArr[1];
                    int M = an.M(72.0f) + ((y08Var.fragmentView.getRootView().getHeight() - iArr[1]) - y08Var.fragmentView.getHeight()) + y08Var.K;
                    float M2 = (width - an.M(16.0f)) / qh4Var.getWidth();
                    float M3 = an.M(22.0f) / M2;
                    y66Var.Z(new r08(M3, M2, y08Var.getThemedColor(ord.X5)));
                    y66Var.C = an.M(22.0f);
                    y66Var.y = true;
                    y66Var.z = true;
                    y66Var.D = 0.5f;
                    y66Var.l = (int) M3;
                    y66Var.k = 0;
                    y66Var.u = true;
                    y66Var.v = true;
                    y66Var.S = true;
                    y66Var.b0 = M2;
                    y66Var.c0 = true;
                    y66Var.a0 = true;
                    y66Var.W = R0;
                    y66Var.X = M;
                    y66Var.o0 = true;
                    y66Var.g0 = true;
                    y66Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void j2(int r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.j2(int, boolean):void");
    }

    @Override
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k1() {
        int P0 = P0();
        if (P0 == 2) {
            if (this.n0 == 0) {
                if (this.s0 == null) {
                    this.s0 = c2();
                }
                HashSet hashSet = new HashSet();
                ArrayList d = p18.d(this.currentAccount);
                int size = d.size();
                int i = 0;
                while (i < size) {
                    Object obj = d.get(i);
                    i++;
                    hashSet.add(Integer.valueOf(((qp7) obj).a));
                }
                HashSet hashSet2 = new HashSet(this.o0);
                hashSet2.retainAll(hashSet);
                p18.n(this.currentAccount, hashSet, hashSet2);
                this.n0 = (byte) 2;
                g2(this.b[1]);
                h2(true);
                p18.l(this.currentAccount, new zz7(this, (byte) 1));
            }
        } else if (P0 == 3) {
            t0(true);
        } else if (!this.f) {
            HashSet hashSet3 = this.d;
            if (!hashSet3.isEmpty() && !hashSet3.equals(this.e)) {
                this.f = true;
                h2(true);
                j2d j2dVar = new j2d();
                j2dVar.category_ids.addAll(hashSet3);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(j2dVar, new pk7(this, j2dVar, (byte) 4)), this.classGuid);
            }
        }
    }

    public final void k2(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].k) == null) {
            return;
        }
        frameLayout.setTranslationY(T0(i) - an.M(4.0f));
    }

    public final void l1(org.telegram.tgnet.TLObject r18, defpackage.u08 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.l1(org.telegram.tgnet.TLObject, u08):void");
    }

    public final void l2(int i) {
        u08 u08Var;
        int i1;
        String str;
        u08 u08Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        t08 t08Var = u08Var2.h;
        int i2 = 0;
        while (t08Var != null && i2 < t08Var.getChildCount()) {
            View childAt = t08Var.getChildAt(i2);
            if (childAt instanceof qh4) {
                qh4 qh4Var = (qh4) childAt;
                if (qh4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    vh7 message = qh4Var.getMessage();
                    float y = childAt.getY() + t08Var.getTranslationY();
                    oi4 oi4Var = (oi4) u08Var2.d.get(M1(message.k));
                    long E0 = vh7.E0(message.k);
                    Integer num = (Integer) u08Var2.e.get(M1(message.k));
                    if (num != null) {
                        i1 = num.intValue();
                    } else {
                        i1 = message.i1();
                    }
                    int i3 = i1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = t08Var.getPaddingTop();
                    u08Var = u08Var2;
                    float height2 = t08Var.getHeight() - Math.max(t08Var.getPaddingBottom(), this.S);
                    if (oi4Var == null) {
                        oi4Var = K0;
                    }
                    vh7 message2 = qh4Var.getMessage();
                    if (!e1(i, message2)) {
                        str = "card";
                    } else {
                        v08 v08Var = (v08) this.a0.get(I1(i, message2));
                        if (qh4Var.b0 && qh4Var.G0 > qh4Var.H0 && (v08Var == null || v08Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    pi4 a = wtg.a(E0, i3, j, y, height, paddingTop, height2, new oi4(oi4Var.a, oi4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    u08Var2 = u08Var;
                }
            }
            u08Var = u08Var2;
            i2++;
            u08Var2 = u08Var;
        }
        this.c0[i].a.d(arrayList);
    }

    public final void m1(TLObject tLObject) {
        if (this.h) {
            return;
        }
        this.n = false;
        boolean z = tLObject instanceof TL_feed.TL_interestCategories;
        u08[] u08VarArr = this.b;
        if (!z) {
            this.r = true;
            g2(u08VarArr[0]);
            return;
        }
        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
        int i = this.currentAccount;
        p18 e = p18.e(i);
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
        h2(false);
        g2(u08VarArr[0]);
    }

    public final void m2() {
        zt1 zt1Var;
        int i;
        int i2;
        float f;
        int i3;
        if (this.H != null && (zt1Var = this.x) != null) {
            int currentPosition = zt1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float V1 = an.V1(U1(currentPosition), U1(i), abs);
            float R0 = (R0() - an.M(9.0f)) - V1;
            float U0 = U0();
            this.H.setTranslationY(an.V1(R0, U0, this.I));
            this.x.setTranslationY((U0 - R0) * this.I);
            float V12 = an.V1(1.0f - (V1 / an.M(48.0f)), 1.0f, this.I);
            this.H.setAlpha(V12);
            mp3 mp3Var = this.H;
            int i4 = 4;
            if (V12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            mp3Var.setVisibility(i2);
            this.H.setBlurredBackgroundVisibility(this.I);
            mp3 mp3Var2 = this.H;
            if (this.I > 0.0f) {
                f = an.M(1.0f);
            } else {
                f = 0.0f;
            }
            mp3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.I;
            m08 m08Var = this.y;
            if (m08Var != null) {
                m08Var.setAlpha(f3);
            }
            t4b t4bVar = this.W;
            if (t4bVar != null) {
                t4bVar.setAlpha(f3);
                t4b t4bVar2 = this.W;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                t4bVar2.setVisibility(i3);
                n4b n4bVar = this.simpleActionBar;
                if (n4bVar != null) {
                    n4bVar.setMenuPillAlpha(f3);
                }
            }
            View backButton = this.simpleActionBar.getBackButton();
            if (backButton != null) {
                backButton.setAlpha(f3);
                if (f3 > 0.0f) {
                    i4 = 0;
                }
                backButton.setVisibility(i4);
                this.simpleActionBar.invalidate();
            }
            k2(0);
            k2(1);
        }
    }

    public final void n1(org.telegram.tgnet.TLObject r18, defpackage.u08 r19, int r20, boolean r21, java.lang.String r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y08.n1(org.telegram.tgnet.TLObject, u08, int, boolean, java.lang.String, boolean):void");
    }

    public final a18 o0(int i) {
        boolean z;
        if (i >= 0) {
            a18[] a18VarArr = this.y0;
            if (i < a18VarArr.length) {
                if (a18VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a18VarArr[i] = new a18(i2, z);
                }
                return a18VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void o1(u08 u08Var, int i, vs7 vs7Var) {
        boolean z;
        if (!this.h) {
            u08Var.D = false;
            u08Var.E = true;
            if (vs7Var != null) {
                ArrayList arrayList = vs7Var.c;
                ArrayList arrayList2 = vs7Var.b;
                ArrayList arrayList3 = vs7Var.a;
                if (!arrayList2.isEmpty()) {
                    getMessagesController().q4(arrayList2, true);
                }
                if (!arrayList.isEmpty()) {
                    getMessagesController().j4(arrayList, true);
                }
                if (i == 0 && this.i0 == 0) {
                    this.i0 = vs7Var.f;
                }
                if (i == 0 && !arrayList3.isEmpty() && Math.max(0L, System.currentTimeMillis() - this.i0) >= 3600000) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !u08Var.u) {
                    u08Var.A = true;
                }
                if (u08Var.a.isEmpty() && !arrayList3.isEmpty() && !z) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        q0(u08Var, (TLRPC.Message) obj, -1);
                    }
                    u08Var.I = vs7Var.d;
                    u08Var.J = vs7Var.e;
                    u08Var.u = true;
                    t08 t08Var = u08Var.h;
                    if (t08Var != null) {
                        t08Var.j3.O(false);
                        if (i == 0) {
                            t08 t08Var2 = this.b[0].h;
                            String string = kq7.w1(this.currentAccount).d4.getString("news_for_you_post", null);
                            if (t08Var2 != null) {
                                wde wdeVar = t08Var2.j3;
                                if (string != null) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= wdeVar.H.size()) {
                                            break;
                                        }
                                        lce G = wdeVar.G(i3);
                                        if (G != null) {
                                            Object obj2 = G.H;
                                            if ((obj2 instanceof vh7) && string.equals(M1(((vh7) obj2).k))) {
                                                t08Var2.i3.g1(i3, kq7.w1(this.currentAccount).d4.getInt("news_for_you_offset", 0));
                                                break;
                                            }
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                        u08Var.h.post(new xz7(this, i, (byte) 4));
                    }
                    A1(i);
                    return;
                }
            }
            if (!u08Var.u) {
                y1(i, false);
            } else if (u08Var.G) {
                A1(i);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.Q) {
            if (z) {
                E0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).w()) {
            return;
        }
        a1();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, e38.Q);
        getNotificationCenter().b(this, 1);
        getNotificationCenter().b(this, e38.R);
        getNotificationCenter().b(this, e38.S);
        getNotificationCenter().b(this, e38.W3);
        this.t0 = getMessagesController().L3();
        getNotificationCenter().b(this, e38.r);
        w1();
        this.k0 = p18.e(this.currentAccount).c ? 1 : 0;
        int i2 = this.currentAccount;
        ConnectionsManager.getInstance(i2).sendRequest(new asc((byte) 16), new vy0(i2, (byte) 3));
        this.i0 = kq7.w1(this.currentAccount).d4.getLong("news_for_you_viewed", 0L);
        while (true) {
            mi4[] mi4VarArr = this.c0;
            if (i >= mi4VarArr.length) {
                break;
            }
            int i3 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            mi4VarArr[i] = new mi4(i3, str);
            i++;
        }
        an.i3(this.d0, 100L);
        String i4 = ni4.i(this.currentAccount);
        if (i4 != null) {
            ni4.e.postRunnable(new hz2(i4, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        mi4[] mi4VarArr;
        u08[] u08VarArr;
        HashMap hashMap = this.G0;
        for (x08 x08Var : hashMap.values()) {
            getFileLoader().f(x08Var.b);
        }
        hashMap.clear();
        a1();
        this.h = true;
        an.r(this.d0);
        xi4 xi4Var = this.e0;
        xi4Var.e &= xi4Var.d;
        xi4Var.b();
        for (mi4 mi4Var : this.c0) {
            mi4Var.a.b(false);
            mi4Var.a();
        }
        z8b z8bVar = this.Y.c;
        if (z8bVar != null) {
            z8bVar.d();
        }
        for (v08 v08Var : this.Z.values()) {
            z8b z8bVar2 = v08Var.c;
            if (z8bVar2 != null) {
                z8bVar2.d();
            }
        }
        for (v08 v08Var2 : this.a0.values()) {
            z8b z8bVar3 = v08Var2.c;
            if (z8bVar3 != null) {
                z8bVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.remove(this);
        }
        yz7 yz7Var = this.V;
        if (yz7Var != null) {
            an.r(yz7Var);
        }
        getNotificationCenter().n(this, e38.Q);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, e38.R);
        getNotificationCenter().n(this, e38.S);
        getNotificationCenter().n(this, e38.W3);
        getNotificationCenter().n(this, e38.r);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (u08 u08Var : this.b) {
            i08 i08Var = u08Var.K;
            if (i08Var != null) {
                an.r(i08Var);
                u08Var.K.run();
            }
            u08Var.h = null;
            u08Var.i = null;
            u08Var.j = null;
            u08Var.k = null;
            u08Var.l = null;
            u08Var.m = null;
            u08Var.n = null;
            u08Var.o = null;
            u08Var.p = null;
            u08Var.q = null;
            u08Var.r = null;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.j0) {
            R1();
        }
    }

    @Override
    public final void onResume() {
        zt1 zt1Var;
        super.onResume();
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null || !((ActionBarLayout) yw5Var).w()) {
            a1();
        }
        C0();
        if (this.g0 && (zt1Var = this.x) != null) {
            A1(zt1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            bb5 bb5Var = this.a;
            if (bb5Var != null) {
                bb5Var.a(getThemedColor(ord.X5));
            }
            mp3 mp3Var = this.H;
            if (mp3Var != null) {
                mp3Var.updateColors();
            }
            getThemedColor(ord.h6);
            for (int i = 0; i < 2; i++) {
                u08 u08Var = this.b[i];
                int i2 = ord.Bi;
                int themedColor = getThemedColor(i2);
                TextView textView = u08Var.o;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = u08Var.n;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = u08Var.m;
                if (linearLayout != null) {
                    int M = an.M(19.0f);
                    int themedColor2 = getThemedColor(ord.xi);
                    int q1 = ord.q1(0.18f, getThemedColor(i2));
                    linearLayout.setBackground(ord.h0(M, M, M, M, themedColor2, q1, q1));
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            a1();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.I0;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.I0;
            if (z) {
                f = 1.0f - f;
            }
            wbVar2.setAlpha(f);
        }
    }

    public final rh4 p1(Context context, boolean z) {
        return new rh4(this.resourceProvider, context, !z);
    }

    @Override
    public final void q(w9f w9fVar) {
        int i = w9fVar.a.f(8).d;
        if (this.S == i) {
            return;
        }
        this.S = i;
        h2(false);
    }

    public final boolean q0(u08 u08Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = vh7.E0(message) + ":" + message.id;
            HashSet hashSet = u08Var.b;
            ArrayList arrayList = u08Var.a;
            if (hashSet.add(str)) {
                vh7 vh7Var = new vh7(this.currentAccount, message, false, false);
                if (u08Var == this.b[2]) {
                    vh7Var.Y5(this.U, true);
                }
                HashMap hashMap = u08Var.e;
                String M1 = M1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(M1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(M1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long E0 = vh7.E0(vh7Var.k);
                    long j = vh7Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = u08Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof vh7) {
                            vh7 vh7Var2 = (vh7) obj;
                            TLRPC.Message message2 = vh7Var2.k;
                            if (message2.grouped_id == j && vh7.E0(message2) == E0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(vh7Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = qz6.s(vh7Var2);
                                }
                                arrayList2.add(vh7Var);
                                Collections.sort(arrayList2, new sv7((byte) 1));
                                if (TextUtils.isEmpty(vh7Var2.k.message) && !TextUtils.isEmpty(vh7Var.k.message)) {
                                    identityHashMap.remove(vh7Var2);
                                    arrayList.set(i2, vh7Var);
                                } else {
                                    vh7Var = vh7Var2;
                                }
                                identityHashMap.put(vh7Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(vh7Var);
                    return true;
                }
                arrayList.add(i, vh7Var);
                return true;
            }
        }
        return false;
    }

    public final void q1(TLObject tLObject, j2d j2dVar) {
        if (this.h) {
            return;
        }
        this.f = false;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            HashSet hashSet = this.e;
            hashSet.clear();
            hashSet.addAll(j2dVar.category_ids);
            int i = this.currentAccount;
            ArrayList<Integer> arrayList = j2dVar.category_ids;
            TL_feed.TL_interestCategories f = p18.f(i);
            if (f != null) {
                f.selected = new ArrayList<>(arrayList);
                p18.e(i).r(i);
            }
            this.s = true;
            u08[] u08VarArr = this.b;
            for (int size = u08VarArr[0].a.size() - 1; size >= 0; size--) {
                if (u08VarArr[0].a.get(size) instanceof e3c) {
                    u08VarArr[0].a.remove(size);
                }
            }
            g2(u08VarArr[0]);
            q51 Q = x51.b0(this).Q(2131623990, 36, qo6.M0(2131747866, null));
            u41 u41Var = Q.e;
            Q.l = true;
            u41Var.pillStyle = true;
            u41Var.f();
            if (u41Var instanceof x41) {
                int themedColor = getThemedColor(ord.qj);
                ((x41) u41Var).a.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(themedColor), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(themedColor), 0.33333334f, 0.33333334f, 0.33333334f, 0.0f, 0.0f}));
            }
            Q.j();
        } else {
            ayb.v(null, 2131747867, x51.b0(this), null);
        }
        h2(true);
    }

    public final void r1() {
        zp5.V0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void s0(boolean z) {
        if (this.n0 != 0) {
            return;
        }
        if (this.s0 == null) {
            this.s0 = c2();
        }
        int i = this.currentAccount;
        if (!kq7.w1(i).d4.getBoolean("news_src_archive_answered", false)) {
            kq7.w1(i).d4.edit().putBoolean("news_src_archive_answered", true).apply();
        }
        p18 e = p18.e(i);
        e.a = z;
        e.q(i);
        if (b2() != 2) {
            this.n0 = (byte) 1;
        }
        this.r0 = false;
        g2(this.b[1]);
        p18.l(this.currentAccount, new zz7(this, (byte) 1));
    }

    public final void s1(y66 y66Var, z08 z08Var) {
        y66Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = z08Var.b;
            x51 b0 = x51.b0(this);
            krd krdVar = this.resourceProvider;
            yz7 yz7Var = new yz7(this, (byte) 6);
            h08 h08Var = new h08(this, z08Var, (byte) 3);
            int i2 = zs9.u1;
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new gd5(parentActivity, krdVar, 0L, bArr, h08Var, b0, yz7Var, i));
        }
    }

    public final void t0(boolean z) {
        if (this.w0) {
            return;
        }
        if (z) {
            p18.o(this.currentAccount, this.x0);
        }
        int i = this.currentAccount;
        if (!kq7.w1(i).d4.getBoolean("news_tr_answered", false)) {
            kq7.w1(i).d4.edit().putBoolean("news_tr_answered", true).apply();
        }
        p18 e = p18.e(i);
        e.d = z;
        e.q(i);
        this.w0 = true;
        g2(this.b[0]);
        h2(true);
        if (z) {
            p18.k(this.currentAccount, new zz7(this, (byte) 0));
        } else {
            an.i3(new yz7(this, (byte) 4), 420L);
        }
        v0();
    }

    public final void t1() {
        if (this.w0) {
            return;
        }
        this.v0 = true;
        HashSet hashSet = this.x0;
        hashSet.clear();
        HashSet g = p18.g(this.currentAccount);
        if (g == null) {
            g = p18.c(this.currentAccount);
        }
        hashSet.addAll(g);
        hashSet.remove(e28.l(this.currentAccount));
        g2(this.b[0]);
        h2(true);
    }

    public final void u0(int i) {
        View m;
        float Z0;
        float Z02;
        float max;
        q08 q08Var = this.b0[i];
        t08 t08Var = this.b[i].h;
        if (q08Var != null && t08Var != null && (m = t08Var.i3.m(q08Var.e)) != null) {
            boolean z = q08Var.h;
            v08 v08Var = this.Y;
            if (z) {
                float Z03 = Z0(m, -1.0f);
                float f = q08Var.i - (q08Var.j * Z03);
                float f2 = q08Var.k;
                if (f2 >= 1.0f) {
                    max = 0.0f;
                } else {
                    max = Math.max(0.0f, Math.min(1.0f, (v08Var.a - f2) / (1.0f - f2)));
                }
                float f3 = q08Var.n;
                float f4 = 1.0f - max;
                Z0 = f3 - (Math.max(0.0f, f3 - q08Var.l) * f4);
                float f5 = q08Var.o;
                float max2 = (Math.max(0.0f, q08Var.m - f5) * f4) + f5;
                if (f + Z03 > max2) {
                    f = max2 - Z03;
                }
                if (f >= Z0) {
                    Z0 = f;
                }
            } else {
                if (!q08Var.d) {
                    q08Var.b = Math.round(Z02) - ((q08Var.f + q08Var.g) - (Z0(m, v08Var.b) / 2.0f));
                    q08Var.d = true;
                }
                Z0 = ((q08Var.f + q08Var.g) - (Z0(m, -1.0f) / 2.0f)) + q08Var.b;
            }
            q08Var.a = Z0;
            q08Var.c = true;
            t08Var.i3.g1(q08Var.e, Math.round(Z0) - t08Var.getPaddingTop());
        }
    }

    public final void u1(String str) {
        if (str.equals(e28.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.x0;
        if (equals) {
            l2h.b(this, fi4.S, e28.l(this.currentAccount), new HashSet(hashSet), null, new zz7(this, (byte) 6));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g2(this.b[0]);
        h2(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        u08[] u08VarArr;
        for (u08 u08Var : this.b) {
            if (u08Var.h != null) {
                for (int i = 0; i < u08Var.h.getChildCount(); i++) {
                    View childAt = u08Var.h.getChildAt(i);
                    if (childAt instanceof qh4) {
                        ((qh4) childAt).D(true);
                    }
                }
            }
        }
        e2(0);
    }

    public final void v1() {
        this.glassEngine.g();
    }

    public final void w1() {
        if (!this.h && !kq7.w1(this.currentAccount).d4.getBoolean("news_src_archive_answered", false)) {
            kq7 messagesController = getMessagesController();
            if (!messagesController.Y1.get(1) && messagesController.Y0(1).size() < 1000) {
                boolean z = messagesController.Z1.get(1);
                boolean z2 = !z;
                if (!z || !messagesController.a2.get(1)) {
                    messagesController.i3(1, -1, 100, z2, null);
                }
            }
        }
    }

    @Override
    public final void x() {
        int i;
        if (this.R) {
            i = 2;
        } else {
            zt1 zt1Var = this.x;
            if (zt1Var != null) {
                i = zt1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            u08[] u08VarArr = this.b;
            if (u08VarArr[i].h != null) {
                if (i == 1 && u08VarArr[1].H) {
                    E1(1);
                } else {
                    S1(i);
                }
            }
        }
    }

    public final void x0(qi4 qi4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e0.a(qi4Var, z, z2);
        ni4.c(this.currentAccount, qi4Var, str);
    }

    public final void x1() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TLMethod<>(), new c08(this, (byte) 0)), this.classGuid);
        }
    }

    public final void y0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().q4(arrayList, false);
        getMessagesController().j4(arrayList2, false);
        getMessagesStorage().r1(arrayList, arrayList2, true, true);
    }

    public final void y1(int i, boolean z) {
        boolean z2;
        TLMethod<?> tLMethod;
        h3c h3cVar;
        n08 n08Var;
        u08 u08Var = this.b[i];
        if (!this.h) {
            if (u08Var.t) {
                u08Var.x |= z;
            } else if (z || !u08Var.v) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.U)) {
                        if (!z && (this.V != null || !u08Var.u)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.U;
                u08Var.y = z;
                u08Var.z = z;
                if (z) {
                    u08Var.f.clear();
                    u08Var.H = false;
                    if (i == 0 || i == 1) {
                        j2(i, true);
                    }
                }
                if (z && (n08Var = u08Var.j) != null) {
                    n08Var.setRefreshing(true);
                }
                u08Var.t = true;
                u08Var.B = false;
                u08Var.w = false;
                g2(u08Var);
                if (z) {
                    P1(i);
                }
                if (i == 0 && u08Var.A) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != 0 && i != 2) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.limit = 30;
                    if (z) {
                        h3cVar = null;
                    } else {
                        h3cVar = u08Var.I;
                    }
                    tLMethod2.offset_position = h3cVar;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.limit = 30;
                    if (i == 2) {
                        tLMethod3.query = str;
                    }
                    tLMethod3.refresh = z2;
                    u08Var.A = false;
                    tLMethod = tLMethod3;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new kh1(this, u08Var, i, z2, str, z)), this.classGuid);
            }
        }
    }

    public final void z0(int i) {
        this.H0[i] = -1;
        u08 u08Var = this.b[i];
        Iterator it = this.G0.entrySet().iterator();
        while (it.hasNext()) {
            x08 x08Var = (x08) ((Map.Entry) it.next()).getValue();
            if (x08Var.c == i) {
                ArrayList arrayList = u08Var.a;
                vh7 vh7Var = x08Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == vh7Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(x08Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void z1(u08 u08Var) {
        t08 t08Var;
        int i;
        int i2;
        if (!this.h && (t08Var = u08Var.h) != null) {
            int K02 = t08Var.i3.K0();
            int M0 = u08Var.h.i3.M0();
            if (K02 >= 0) {
                TLRPC.Message message = null;
                while (K02 <= M0) {
                    lce G = u08Var.h.j3.G(K02);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof vh7) {
                            TLRPC.Message message2 = ((vh7) obj).k;
                            if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K02++;
                }
                if (message != null) {
                    ?? tLObject = new TLObject();
                    tLObject.date = message.date;
                    tLObject.peer = message.peer_id;
                    tLObject.id = message.id;
                    if (d1(tLObject, u08Var.J)) {
                        u08Var.J = tLObject;
                        at7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new rn7(messagesStorage, u08Var.I, u08Var.J, (byte) 9));
                        j2(1, true);
                        i08 i08Var = u08Var.K;
                        if (i08Var != null) {
                            an.r(i08Var);
                        }
                        i08 i08Var2 = new i08(this, u08Var, (byte) 1);
                        u08Var.K = i08Var2;
                        an.i3(i08Var2, 500L);
                    }
                }
            }
        }
    }

    @Override
    public final void y() {
    }
}
