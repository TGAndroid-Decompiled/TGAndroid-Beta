package defpackage;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wo9 {
    public final n19 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final o39 g = new o39(this, (byte) 23);
    public vo9 d = b();

    public wo9(n19 n19Var) {
        this.a = n19Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                pageCaption.text = new TL_iv.textEmpty();
                pageCaption.credit = new TL_iv.textEmpty();
                pageBlock.caption = pageCaption;
            }
            int i = 0;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList = pageblockblockquoteblocks.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    pageblockblockquoteblocks.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TL_iv.PageBlock pageBlock2 = arrayList.get(i2);
                    i2++;
                    e(pageBlock2);
                }
                if (pageblockblockquoteblocks.caption == null) {
                    pageblockblockquoteblocks.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                }
            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                if (pageblockmath.source == null) {
                    pageblockmath.source = "";
                }
            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                if (pageblockmap.geo == null) {
                    pageblockmap.geo = new TLRPC.TL_geoPointEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    TL_iv.pageTableRow pagetablerow = arrayList2.get(i3);
                    i3++;
                    TL_iv.pageTableRow pagetablerow2 = pagetablerow;
                    if (pagetablerow2 != null) {
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            TL_iv.pageTableCell pagetablecell = arrayList3.get(i4);
                            i4++;
                            TL_iv.pageTableCell pagetablecell2 = pagetablecell;
                            if (pagetablecell2 != null && pagetablecell2.text == null) {
                                pagetablecell2.text = new TL_iv.textEmpty();
                            }
                        }
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                ArrayList<TL_keyboard.PageButton> arrayList4 = pageblockbuttonrow.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    pageblockbuttonrow.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    TL_keyboard.PageButton pageButton = arrayList4.get(i);
                    i++;
                    TL_keyboard.PageButton pageButton2 = pageButton;
                    if (pageButton2 != null && pageButton2.text == null) {
                        pageButton2.text = new TL_iv.textEmpty();
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList5 = pageblockcollage.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    pageblockcollage.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    TL_iv.PageBlock pageBlock3 = arrayList5.get(i);
                    i++;
                    e(pageBlock3);
                }
            } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList6 = pageblockslideshow.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    pageblockslideshow.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    TL_iv.PageBlock pageBlock4 = arrayList6.get(i);
                    i++;
                    e(pageBlock4);
                }
            }
        }
    }

    public final void a(defpackage.vo9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo9.a(vo9):void");
    }

    public final vo9 b() {
        to9 to9Var;
        fn9 fn9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        uo9[] uo9VarArr;
        n19 n19Var = this.a;
        ArrayList arrayList3 = ((jq9) n19Var.b).u3;
        HashMap hashMap = new HashMap();
        vo9 vo9Var = this.d;
        if (vo9Var != null) {
            for (uo9 uo9Var : vo9Var.a) {
                hashMap.put(Long.valueOf(uo9Var.a), uo9Var);
            }
        }
        uo9[] uo9VarArr2 = new uo9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            vl0 vl0Var = (vl0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = vl0Var.b;
            ArrayList arrayList4 = vl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            uo9 uo9Var2 = (uo9) hashMap.get(Long.valueOf(vl0Var.a));
            if (uo9Var2 != null && uo9Var2.c == vl0Var.c && uo9Var2.d == vl0Var.d && uo9Var2.e == vl0Var.e && uo9Var2.f == vl0Var.f && uo9Var2.g == vl0Var.i && uo9Var2.h == vl0Var.g) {
                ArrayList arrayList5 = uo9Var2.i;
                ArrayList arrayList6 = vl0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (uo9Var2.j.equals(arrayList4) && Arrays.equals(uo9Var2.b, byteArray)) {
                    uo9VarArr2[i2] = uo9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = vl0Var.a;
            int i4 = vl0Var.c;
            int i5 = vl0Var.d;
            boolean z = vl0Var.e;
            boolean z2 = vl0Var.f;
            boolean z3 = vl0Var.i;
            arrayList = arrayList3;
            i67 i67Var = vl0Var.g;
            if (vl0Var.h != null) {
                arrayList2 = new ArrayList(vl0Var.h);
            } else {
                arrayList2 = null;
            }
            uo9VarArr2[i2] = new uo9(j, byteArray, i4, i5, z, z2, z3, i67Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((jq9) n19Var.b).findFocus();
        if (findFocus instanceof yn9) {
            yn9 yn9Var = (yn9) findFocus;
            int selectionStart = yn9Var.getSelectionStart();
            int selectionEnd = yn9Var.getSelectionEnd();
            rt9 X2 = jq9.X2(yn9Var);
            if (X2 != null && X2.getRow() != null) {
                if (yn9Var == X2.getTitleEditText()) {
                    to9Var = new to9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    ut9 q = X2.q(yn9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    to9Var = new to9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (yn9Var instanceof fn9) {
                    fn9Var = (fn9) yn9Var;
                } else {
                    ViewParent parent = yn9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof fn9) {
                                fn9Var = (fn9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            fn9Var = null;
                            break;
                        }
                    }
                }
                if (fn9Var != null && fn9Var.getRow() != null) {
                    to9Var = new to9(-1, selectionStart, selectionEnd, fn9Var.getRow().a);
                } else {
                    while (yn9Var != 0 && !(yn9Var instanceof fu9)) {
                        ViewParent parent2 = yn9Var.getParent();
                        if (parent2 instanceof View) {
                            yn9Var = (View) parent2;
                        } else {
                            yn9Var = 0;
                        }
                    }
                    if (yn9Var instanceof fu9) {
                        fu9 fu9Var = (fu9) yn9Var;
                        if (fu9Var.getRow() != null) {
                            to9Var = new to9(-1, selectionStart, selectionEnd, fu9Var.getRow().a);
                        }
                    }
                }
            }
            return new vo9(uo9VarArr2, to9Var);
        }
        to9Var = to9.e;
        return new vo9(uo9VarArr2, to9Var);
    }

    public final void c() {
        bm.r(this.g);
        if (this.e && !this.f) {
            vo9 b = b();
            this.e = false;
            vo9 vo9Var = this.d;
            if (vo9Var != null) {
                uo9[] uo9VarArr = vo9Var.a;
                uo9[] uo9VarArr2 = b.a;
                if (uo9VarArr.length == uo9VarArr2.length) {
                    for (int i = 0; i < uo9VarArr.length; i++) {
                        if (uo9VarArr[i] == uo9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            vo9 vo9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(vo9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((jq9) this.a.b).q3.F();
        }
    }

    public final void d() {
        bm.r(this.g);
        c();
    }

    public final void f(int i, int i2) {
        if (!this.f) {
            if (i <= 16 && i2 <= 16) {
                return;
            }
            d();
        }
    }

    public final void g() {
        if (this.f) {
            return;
        }
        this.e = true;
        o39 o39Var = this.g;
        bm.r(o39Var);
        bm.g3(o39Var, 800L);
        ((jq9) this.a.b).q3.F();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        bm.r(this.g);
        this.e = true;
        c();
    }

    public final void i() {
        d();
        ArrayDeque arrayDeque = this.c;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.b.addLast(this.d);
        vo9 vo9Var = (vo9) arrayDeque.removeLast();
        this.d = vo9Var;
        a(vo9Var);
    }

    public final void j() {
        bm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((jq9) this.a.b).q3.F();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        vo9 vo9Var = (vo9) arrayDeque.removeLast();
        this.d = vo9Var;
        a(vo9Var);
    }
}
