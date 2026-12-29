package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public final class zs6 extends xrg {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final gt6 e = new gt6(new wki((byte) 21), new Object());
    public final ArrayDeque f;

    public zs6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof xs6) {
                list.add(((xs6) obj).a);
            } else if (obj instanceof ys6) {
                C((ys6) obj, list, i);
            }
        }
    }

    public static int B(rq6 rq6Var) {
        nie nieVar;
        String str;
        rq6 rq6Var2 = (rq6) rq6Var.c;
        if (rq6Var2 instanceof n88) {
            rq6 rq6Var3 = (rq6) rq6Var2.c;
            if ((rq6Var3 instanceof nie) && (str = (nieVar = (nie) rq6Var3).g) != null) {
                int i = 3;
                if (str.length() >= 3) {
                    int i2 = 0;
                    if (str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt = str.charAt(1);
                        if (charAt != ' ') {
                            if (charAt == 'x' || charAt == 'X') {
                                i2 = 1;
                            } else {
                                return -1;
                            }
                        }
                        if (str.length() > 3 && str.charAt(3) == ' ') {
                            i = 4;
                        }
                        nieVar.g = str.substring(i);
                        return i2;
                    }
                    return -1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public static void C(ys6 ys6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        wo5 wo5Var = ys6Var.a;
        ArrayList arrayList = ys6Var.c;
        String str2 = wo5Var.a;
        if (str2 == null) {
            lowerCase = "";
        } else {
            lowerCase = str2.toLowerCase();
        }
        if (i >= 64) {
            A(arrayList, list, i + 1);
            return;
        }
        switch (lowerCase.hashCode()) {
            case -1857640538:
                if (lowerCase.equals("summary")) {
                    return;
                }
                break;
            case -1268861541:
                str = "footer";
                lowerCase.equals(str);
                break;
            case -1221270899:
                str = "header";
                lowerCase.equals(str);
                break;
            case -732377866:
                str = "article";
                lowerCase.equals(str);
                break;
            case 112:
                str = "p";
                lowerCase.equals(str);
                break;
            case 99473:
                str = "div";
                lowerCase.equals(str);
                break;
            case 108835:
                str = "nav";
                lowerCase.equals(str);
                break;
            case 3343801:
                str = "main";
                lowerCase.equals(str);
                break;
            case 93111608:
                str = "aside";
                lowerCase.equals(str);
                break;
            case 1557721666:
                if (lowerCase.equals("details")) {
                    TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
                    Map map = wo5Var.c;
                    int i2 = 0;
                    if (map != null && map.containsKey("open")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pageblockdetails.open = z;
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z2 = obj instanceof ys6;
                        if (z2) {
                            ys6 ys6Var2 = (ys6) obj;
                            if ("summary".equalsIgnoreCase(ys6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, ys6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = dt6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof xs6) {
                            arrayList2.add(((xs6) obj).a);
                        } else if (z2) {
                            C((ys6) obj, arrayList2, i + 1);
                        }
                    }
                    pageblockdetails.blocks.addAll(arrayList2);
                    list.add(pageblockdetails);
                    return;
                }
                break;
            case 1970241253:
                str = "section";
                lowerCase.equals(str);
                break;
        }
        A(arrayList, list, i + 1);
    }

    public static void w(StringBuilder sb, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof xs6) {
                TL_iv.PageBlock pageBlock = ((xs6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(dt6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(dt6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(dt6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof ys6) {
                w(sb, ((ys6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wo5 wo5Var = (wo5) it.next();
            arrayList.add(wo5Var);
            ArrayList arrayList2 = wo5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(km0 km0Var) {
        for (TL_iv.RichText richText : dt6.p(dt6.n(km0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(a31 a31Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (rq6 rq6Var = (rq6) a31Var.c; rq6Var != null; rq6Var = (rq6) rq6Var.f) {
            if (rq6Var instanceof ie6) {
                int B = B(rq6Var);
                ?? tLObject = new TLObject();
                if (B >= 0) {
                    boolean z = true;
                    tLObject.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tLObject.checked = z;
                }
                tLObject.text = dt6.b(dt6.n(rq6Var, pageblocklist));
                pageblocklist.items.add(tLObject);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(gf4 gf4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = dt6.b(dt6.l(gf4Var.k));
        String str = gf4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(dm5 dm5Var) {
        TL_iv.RichText b = dt6.b(dt6.n(dm5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (dm5Var.g) {
            case 1:
                TL_iv.pageBlockHeading1 pageblockheading1 = new TL_iv.pageBlockHeading1();
                pageblockheading1.text = b;
                x(pageblockheading1);
                return;
            case 2:
                TL_iv.pageBlockHeading2 pageblockheading2 = new TL_iv.pageBlockHeading2();
                pageblockheading2.text = b;
                x(pageblockheading2);
                return;
            case 3:
                TL_iv.pageBlockHeading3 pageblockheading3 = new TL_iv.pageBlockHeading3();
                pageblockheading3.text = b;
                x(pageblockheading3);
                return;
            case 4:
                TL_iv.pageBlockHeading4 pageblockheading4 = new TL_iv.pageBlockHeading4();
                pageblockheading4.text = b;
                x(pageblockheading4);
                return;
            case 5:
                TL_iv.pageBlockHeading5 pageblockheading5 = new TL_iv.pageBlockHeading5();
                pageblockheading5.text = b;
                x(pageblockheading5);
                return;
            case 6:
                TL_iv.pageBlockHeading6 pageblockheading6 = new TL_iv.pageBlockHeading6();
                pageblockheading6.text = b;
                x(pageblockheading6);
                return;
            default:
                TL_iv.pageBlockHeader pageblockheader = new TL_iv.pageBlockHeader();
                pageblockheader.text = b;
                x(pageblockheader);
                return;
        }
    }

    @Override
    public final void h(to5 to5Var) {
        StringBuilder sb = this.d;
        String str = to5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            ug4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(cw5 cw5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = dt6.b(dt6.l(cw5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(be6 be6Var) {
        boolean z;
        if (be6Var instanceof dge) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (rq6 rq6Var = (rq6) ((dge) be6Var).c; rq6Var != null; rq6Var = (rq6) rq6Var.f) {
                boolean z2 = rq6Var instanceof oge;
                if (z2 || (rq6Var instanceof fge)) {
                    for (rq6 rq6Var2 = (rq6) rq6Var.c; rq6Var2 != null; rq6Var2 = (rq6) rq6Var2.f) {
                        if (rq6Var2 instanceof ehe) {
                            ArrayList<jkc> arrayList = pageblocktable.rows;
                            jkc jkcVar = new jkc();
                            for (rq6 rq6Var3 = (rq6) ((ehe) rq6Var2).c; rq6Var3 != null; rq6Var3 = (rq6) rq6Var3.f) {
                                if (rq6Var3 instanceof mge) {
                                    ArrayList<ikc> arrayList2 = jkcVar.cells;
                                    mge mgeVar = (mge) rq6Var3;
                                    ?? tLObject = new TLObject();
                                    if (!z2 && !mgeVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    tLObject.header = z;
                                    kge kgeVar = mgeVar.h;
                                    if (kgeVar == kge.b) {
                                        tLObject.align_center = true;
                                    } else if (kgeVar == kge.c) {
                                        tLObject.align_right = true;
                                    }
                                    tLObject.text = dt6.b(dt6.n(mgeVar, null));
                                    tLObject.flags |= 128;
                                    arrayList2.add(tLObject);
                                }
                            }
                            arrayList.add(jkcVar);
                        }
                    }
                }
            }
            x(pageblocktable);
        } else if (be6Var instanceof x16) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = dt6.h(((x16) be6Var).g);
            x(pageblockparagraph);
        } else {
            v(be6Var);
        }
    }

    @Override
    public final void m(defpackage.p48 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs6.m(p48):void");
    }

    @Override
    public final void n(n88 n88Var) {
        for (TL_iv.RichText richText : dt6.p(dt6.n(n88Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(ile ileVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new xs6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            gt6 gt6Var = this.e;
            int length = sb.length();
            wo5 wo5Var = gt6Var.b;
            while (true) {
                wo5 wo5Var2 = wo5Var.e;
                if (wo5Var2 == null) {
                    break;
                }
                wo5Var = wo5Var2;
            }
            if (length > -1) {
                wo5Var.b(length);
            }
            ArrayList arrayList2 = wo5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            gt6Var.b = new wo5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        ArrayList arrayList3 = new ArrayList();
        z(arrayList3, arrayList);
        HashMap hashMap = new HashMap();
        ArrayList arrayList4 = this.c;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            xs6 xs6Var = (xs6) obj;
            hashMap.put(Integer.valueOf(xs6Var.b), xs6Var);
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(0);
        treeSet.add(Integer.valueOf(sb.length()));
        for (Integer num : hashMap.keySet()) {
            treeSet.add(num);
            treeSet.add(Integer.valueOf(num.intValue() + 1));
        }
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            wo5 wo5Var3 = (wo5) obj2;
            treeSet.add(Integer.valueOf(wo5Var3.b));
            treeSet.add(Integer.valueOf(wo5Var3.d));
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = treeSet.iterator();
        Integer num2 = null;
        while (it.hasNext()) {
            Integer num3 = (Integer) it.next();
            if (num2 != null && num3.intValue() > num2.intValue()) {
                int intValue = num2.intValue();
                int intValue2 = num3.intValue();
                if (intValue2 - intValue == 1 && hashMap.containsKey(num2)) {
                    arrayList5.add((xs6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = dt6.b(dt6.l(trim));
                        arrayList5.add(new xs6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new wf6((byte) 7));
        ys6 ys6Var = new ys6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ys6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            xs6 xs6Var2 = (xs6) obj3;
            while (i3 < arrayList3.size() && ((wo5) arrayList3.get(i3)).b <= xs6Var2.b) {
                int i5 = i3 + 1;
                wo5 wo5Var4 = (wo5) arrayList3.get(i3);
                int i6 = wo5Var4.d;
                int i7 = wo5Var4.b;
                if (i6 >= xs6Var2.b) {
                    while (arrayDeque.peek() != ys6Var && ((ys6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    ys6 ys6Var2 = new ys6(wo5Var4, wo5Var4.d);
                    ((ys6) arrayDeque.peek()).c.add(ys6Var2);
                    arrayDeque.push(ys6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != ys6Var && ((ys6) arrayDeque.peek()).b <= xs6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = xs6Var2.a;
            ((ys6) arrayDeque.peek()).c.add(xs6Var2);
        }
        A(ys6Var.c, this.a, 0);
    }
}
