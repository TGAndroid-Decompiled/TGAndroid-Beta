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
import org.telegram.tgnet.tl.TL_iv;
public final class xm6 extends ntd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final en6 e = new en6(new odf((byte) 20), new yk2((byte) 28));
    public final ArrayDeque f;

    public xm6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof vm6) {
                list.add(((vm6) obj).a);
            } else if (obj instanceof wm6) {
                C((wm6) obj, list, i);
            }
        }
    }

    public static int B(yk6 yk6Var) {
        rnb rnbVar;
        String str;
        yk6 yk6Var2 = (yk6) yk6Var.c;
        if (yk6Var2 instanceof j08) {
            yk6 yk6Var3 = (yk6) yk6Var2.c;
            if ((yk6Var3 instanceof rnb) && (str = (rnbVar = (rnb) yk6Var3).g) != null) {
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
                        rnbVar.g = str.substring(i);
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

    public static void C(wm6 wm6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        bk5 bk5Var = wm6Var.a;
        ArrayList arrayList = wm6Var.c;
        String str2 = bk5Var.a;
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
                    Map map = bk5Var.c;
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
                        boolean z2 = obj instanceof wm6;
                        if (z2) {
                            wm6 wm6Var2 = (wm6) obj;
                            if ("summary".equalsIgnoreCase(wm6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, wm6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = bn6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof vm6) {
                            arrayList2.add(((vm6) obj).a);
                        } else if (z2) {
                            C((wm6) obj, arrayList2, i + 1);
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
            if (obj instanceof vm6) {
                TL_iv.PageBlock pageBlock = ((vm6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bn6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bn6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bn6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof wm6) {
                w(sb, ((wm6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bk5 bk5Var = (bk5) it.next();
            arrayList.add(bk5Var);
            ArrayList arrayList2 = bk5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(jl0 jl0Var) {
        for (TL_iv.RichText richText : bn6.p(bn6.n(jl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(g21 g21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (yk6 yk6Var = (yk6) g21Var.c; yk6Var != null; yk6Var = (yk6) yk6Var.f) {
            if (yk6Var instanceof h96) {
                int B = B(yk6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = bn6.b(bn6.n(yk6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(rb4 rb4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = bn6.b(bn6.l(rb4Var.k));
        String str = rb4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(hh5 hh5Var) {
        TL_iv.RichText b = bn6.b(bn6.n(hh5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (hh5Var.g) {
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
    public final void h(yj5 yj5Var) {
        StringBuilder sb = this.d;
        String str = yj5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            fd4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(fr5 fr5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = bn6.b(bn6.l(fr5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(a96 a96Var) {
        boolean z;
        if (a96Var instanceof alb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (yk6 yk6Var = (yk6) ((alb) a96Var).c; yk6Var != null; yk6Var = (yk6) yk6Var.f) {
                boolean z2 = yk6Var instanceof klb;
                if (z2 || (yk6Var instanceof clb)) {
                    for (yk6 yk6Var2 = (yk6) yk6Var.c; yk6Var2 != null; yk6Var2 = (yk6) yk6Var2.f) {
                        if (yk6Var2 instanceof bmb) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (yk6 yk6Var3 = (yk6) ((bmb) yk6Var2).c; yk6Var3 != null; yk6Var3 = (yk6) yk6Var3.f) {
                                if (yk6Var3 instanceof ilb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    ilb ilbVar = (ilb) yk6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !ilbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    glb glbVar = ilbVar.h;
                                    if (glbVar == glb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (glbVar == glb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = bn6.b(bn6.n(ilbVar, null));
                                    pagetablecell.flags |= 128;
                                    arrayList2.add(pagetablecell);
                                }
                            }
                            arrayList.add(pagetablerow);
                        }
                    }
                }
            }
            x(pageblocktable);
        } else if (a96Var instanceof pw5) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = bn6.h(((pw5) a96Var).g);
            x(pageblockparagraph);
        } else {
            v(a96Var);
        }
    }

    @Override
    public final void m(defpackage.iw7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm6.m(iw7):void");
    }

    @Override
    public final void n(j08 j08Var) {
        for (TL_iv.RichText richText : bn6.p(bn6.n(j08Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(jqb jqbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new vm6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            en6 en6Var = this.e;
            int length = sb.length();
            bk5 bk5Var = en6Var.b;
            while (true) {
                bk5 bk5Var2 = bk5Var.e;
                if (bk5Var2 == null) {
                    break;
                }
                bk5Var = bk5Var2;
            }
            if (length > -1) {
                bk5Var.b(length);
            }
            ArrayList arrayList2 = bk5Var.f;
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
            en6Var.b = new bk5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            fd4.g(th, true);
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
            vm6 vm6Var = (vm6) obj;
            hashMap.put(Integer.valueOf(vm6Var.b), vm6Var);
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
            bk5 bk5Var3 = (bk5) obj2;
            treeSet.add(Integer.valueOf(bk5Var3.b));
            treeSet.add(Integer.valueOf(bk5Var3.d));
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
                    arrayList5.add((vm6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = bn6.b(bn6.l(trim));
                        arrayList5.add(new vm6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new cb6((byte) 2));
        wm6 wm6Var = new wm6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(wm6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            vm6 vm6Var2 = (vm6) obj3;
            while (i3 < arrayList3.size() && ((bk5) arrayList3.get(i3)).b <= vm6Var2.b) {
                int i5 = i3 + 1;
                bk5 bk5Var4 = (bk5) arrayList3.get(i3);
                int i6 = bk5Var4.d;
                int i7 = bk5Var4.b;
                if (i6 >= vm6Var2.b) {
                    while (arrayDeque.peek() != wm6Var && ((wm6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    wm6 wm6Var2 = new wm6(bk5Var4, bk5Var4.d);
                    ((wm6) arrayDeque.peek()).c.add(wm6Var2);
                    arrayDeque.push(wm6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != wm6Var && ((wm6) arrayDeque.peek()).b <= vm6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = vm6Var2.a;
            ((wm6) arrayDeque.peek()).c.add(vm6Var2);
        }
        A(wm6Var.c, this.a, 0);
    }
}
