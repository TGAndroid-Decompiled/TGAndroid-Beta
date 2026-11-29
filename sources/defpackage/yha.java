package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.v;
public final class yha implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public yha(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = i;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        byte b = this.a;
        boolean z4 = true;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                jk.c0(i2, (TLRPC.TL_error) obj2, ((zla) obj3).y1, (TLRPC.TL_messages_editMessage) obj, new Object[0]);
                return;
            case 1:
                ((zla) obj3).N0((s67) obj2, (View) obj, i2, false);
                return;
            case 2:
                ((zla) obj3).B0(i2, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case 3:
                wka wkaVar = (wka) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str = (String) obj;
                zla zlaVar = wkaVar.w;
                if (wkaVar.h != 0) {
                    if (i2 == wkaVar.n) {
                        int b2 = wkaVar.b();
                        wkaVar.f = arrayList;
                        wkaVar.s--;
                        int b3 = wkaVar.b();
                        if (wkaVar.s == 0 || b3 != 0) {
                            zlaVar.z1(false);
                        }
                        int i3 = 0;
                        while (true) {
                            uka[] ukaVarArr = zlaVar.n0;
                            if (i3 < ukaVarArr.length) {
                                uka ukaVar = ukaVarArr[i3];
                                if (ukaVar.F == wkaVar.r) {
                                    if (wkaVar.s == 0 && b3 == 0) {
                                        ukaVar.w.d.setText(nd6.a0("NoResultFoundFor", null, 2131747865, str));
                                        ukaVarArr[i3].w.f.setVisibility(8);
                                        ukaVarArr[i3].w.e(false, true);
                                    } else if (b2 == 0) {
                                        zlaVar.i(ukaVar.h, 0, null);
                                    }
                                }
                                i3++;
                            } else {
                                wkaVar.f();
                            }
                        }
                    }
                    wkaVar.h = 0;
                    return;
                }
                return;
            case 4:
                int i4 = this.c;
                sxa sxaVar = new sxa((Context) obj3, i4, aec.h(i4).e(), (wqb) obj2, null);
                sxaVar.o2((TL_stars.SavedStarGift) obj, null);
                sxaVar.show();
                return;
            case 5:
                h6b h6bVar = (h6b) obj3;
                h6bVar.m((Bitmap) obj2, this.c, h6bVar.U, h6bVar.V, (nc8) obj);
                return;
            case 6:
                s8b s8bVar = (s8b) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) obj;
                AbstractSet abstractSet = s8bVar.k;
                int i5 = s8bVar.f;
                AbstractSet abstractSet2 = s8bVar.l;
                s8bVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = s8bVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j = s8bVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(z8b.k0(arrayList2));
                mk9.s("}", sb);
                ArrayList arrayList3 = s8bVar.g;
                arrayList3.clear();
                arrayList3.addAll(tL_stories_stories.pinned_to_top);
                int i6 = s8bVar.c;
                ye7.t1(i6).k4(tL_stories_stories.users, false);
                ye7.t1(i6).d4(tL_stories_stories.chats, false);
                nh7.a0(i6).n1(tL_stories_stories.users, tL_stories_stories.chats, true, true);
                s8bVar.u = false;
                s8bVar.s = tL_stories_stories.count;
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    s8bVar.t((s67) arrayList2.get(i7), false);
                }
                if (abstractSet2.size() >= s8bVar.s) {
                    z = true;
                } else {
                    z = false;
                }
                s8bVar.r = z;
                if (!z) {
                    if (i5 <= 0) {
                        if (i2 == -1) {
                            if (!abstractSet2.isEmpty()) {
                                ArrayList arrayList4 = new ArrayList(abstractSet2);
                                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                                    Integer num = (Integer) arrayList4.get(i8);
                                    int intValue = num.intValue();
                                    if (!arrayList3.contains(num)) {
                                        i2 = intValue;
                                    }
                                }
                            }
                            i2 = -1;
                        }
                        int n = s8bVar.n();
                        Iterator it = abstractSet.iterator();
                        while (it.hasNext()) {
                            Integer num2 = (Integer) it.next();
                            int intValue2 = num2.intValue();
                            if (!abstractSet2.contains(num2) && intValue2 >= i2 && intValue2 <= n) {
                                it.remove();
                                s8bVar.u(intValue2, false);
                            }
                        }
                    }
                } else {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num3 = (Integer) it2.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3)) {
                            it2.remove();
                            s8bVar.u(intValue3, false);
                        }
                    }
                }
                s8bVar.d(true);
                if (s8bVar.r) {
                    HashMap hashMap = s8b.B;
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        s8b.B = hashMap;
                    }
                    hashMap.put(Integer.valueOf(Objects.hash(Integer.valueOf(i6), Integer.valueOf(b4), Long.valueOf(j), Integer.valueOf(i5))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    s8bVar.w();
                }
                s8bVar.x();
                return;
            case 7:
                aib aibVar = (aib) obj3;
                String[] strArr = (String[]) obj2;
                String str2 = (String) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int i9 = aibVar.a;
                iu6 d0 = iu6.d0(i9);
                eh ehVar = new eh(aibVar, str2, this.c, hashSet, arrayList5);
                if (rha.E && aec.h(i9).p()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0.W(strArr, str2, true, ehVar, z2);
                return;
            case 8:
                aib aibVar2 = (aib) obj3;
                String str3 = (String) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (i2 == aibVar2.L) {
                    aibVar2.K = str3;
                    aibVar2.J = (byte) 2;
                    arrayList6.remove(arrayList6.size() - 1);
                    if (!arrayList6.isEmpty()) {
                        aibVar2.y = false;
                        aibVar2.w = false;
                        aibVar2.b();
                        ebb ebbVar = aibVar2.d;
                        if (ebbVar != null) {
                            ebbVar.setVisibility(0);
                            aibVar2.d.invalidate();
                        }
                        aibVar2.x = arrayList6;
                        s30 s30Var = aibVar2.f;
                        if (s30Var != null) {
                            s30Var.f();
                            return;
                        }
                        return;
                    }
                    aibVar2.y = true;
                    aibVar2.f();
                    return;
                }
                return;
            case 9:
                c1 c1Var = (c1) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj2;
                pd7 pd7Var = (pd7) obj;
                if (i2 != brb.wm) {
                    c1Var.run();
                    return;
                }
                brb.km = sparseIntArray;
                pd7Var.run();
                return;
            case 10:
                d0 d0Var = (d0) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ThemeEditorView.EditorAlert editorAlert = d0Var.r;
                v vVar = editorAlert.m1;
                if (i2 == d0Var.d) {
                    d0 d0Var2 = editorAlert.s1;
                    if (vVar.getAdapter() != d0Var2) {
                        editorAlert.z1 = editorAlert.E0();
                        vVar.setAdapter(d0Var2);
                        d0Var2.f();
                    }
                    if (!d0Var.e.isEmpty() && arrayList7.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = (d0Var.e.isEmpty() && arrayList7.isEmpty()) ? false : false;
                    if (z3) {
                        editorAlert.z1 = editorAlert.E0();
                    }
                    d0Var.e = arrayList7;
                    d0Var.f = arrayList8;
                    d0Var.f();
                    if (!z4 && !z3 && (i = editorAlert.z1) > 0) {
                        editorAlert.q1.g1(0, -i);
                        editorAlert.z1 = -1000;
                    }
                    editorAlert.o1.c();
                    return;
                }
                return;
            case 11:
                cub cubVar = (cub) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable drawable = ((tf2) obj2).b;
                if (drawable instanceof lj7) {
                    lj7 lj7Var = (lj7) drawable;
                    lj7Var.r(i2, cub.f(bitmap));
                    lj7Var.s(cubVar.M);
                    cubVar.invalidate();
                    return;
                }
                return;
            case 12:
                lwb lwbVar = (lwb) obj3;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) obj2;
                zv1 zv1Var = (zv1) obj;
                int i10 = 0;
                while (i10 < tL_messageMediaToDo.todo.list.size()) {
                    if (tL_messageMediaToDo.todo.list.get(i10).id == i2) {
                        tL_messageMediaToDo.todo.list.remove(i10);
                        i10--;
                    }
                    i10++;
                }
                int i11 = 0;
                while (i11 < tL_messageMediaToDo.completions.size()) {
                    if (tL_messageMediaToDo.completions.get(i11).id == i2) {
                        tL_messageMediaToDo.completions.remove(i11);
                        if (tL_messageMediaToDo.completions.isEmpty()) {
                            tL_messageMediaToDo.flags &= -2;
                        }
                        i11--;
                    }
                    i11++;
                }
                lwbVar.H.k.media = tL_messageMediaToDo;
                zv1Var.getSendMessagesHelper().s(lwbVar.H, null, null, null, null, null, null, null, false, false, null);
                zv1Var.Hd(false);
                lwbVar.b(false);
                return;
            case 13:
                a0c a0cVar = (a0c) obj3;
                ArrayList arrayList9 = (ArrayList) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                ArrayList arrayList11 = a0cVar.d;
                ArrayList arrayList12 = a0cVar.c;
                if (i2 == a0cVar.f) {
                    arrayList12.clear();
                    arrayList11.clear();
                    if (arrayList9 != null) {
                        arrayList12.addAll(arrayList9);
                        arrayList11.addAll(arrayList10);
                    }
                    a0cVar.f();
                    boolean isEmpty = arrayList12.isEmpty();
                    g44 g44Var = a0cVar.h.r;
                    if (isEmpty) {
                        g44Var.setVisibility(0);
                        return;
                    } else {
                        g44Var.setVisibility(8);
                        return;
                    }
                }
                return;
            default:
                bb0 bb0Var = (bb0) obj3;
                tb0 tb0Var = (tb0) obj2;
                Runnable runnable = (Runnable) obj;
                wu9 wu9Var = (wu9) bb0Var.f;
                try {
                    try {
                        wu9 wu9Var2 = (wu9) bb0Var.c;
                        Objects.requireNonNull(wu9Var2);
                        wu9Var.f(new qdc(wu9Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) bb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            bb0Var.a(tb0Var, i2);
                        } else {
                            wu9Var.f(new cg(bb0Var, tb0Var, i2, (byte) 20));
                        }
                    } catch (rjb unused) {
                        ((wn3) bb0Var.d).E(tb0Var, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public yha(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = obj2;
        this.e = obj3;
    }

    public yha(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
        this.e = obj3;
    }

    public yha(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = i;
    }
}
