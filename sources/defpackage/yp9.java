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
public final class yp9 {
    public final a09 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final j49 g = new j49(this, (byte) 24);
    public xp9 d = b();

    public yp9(a09 a09Var) {
        this.a = a09Var;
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

    public final void a(defpackage.xp9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp9.a(xp9):void");
    }

    public final xp9 b() {
        vp9 vp9Var;
        fo9 fo9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        wp9[] wp9VarArr;
        a09 a09Var = this.a;
        ArrayList arrayList3 = ((kr9) a09Var.b).u3;
        HashMap hashMap = new HashMap();
        xp9 xp9Var = this.d;
        if (xp9Var != null) {
            for (wp9 wp9Var : xp9Var.a) {
                hashMap.put(Long.valueOf(wp9Var.a), wp9Var);
            }
        }
        wp9[] wp9VarArr2 = new wp9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            wl0 wl0Var = (wl0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = wl0Var.b;
            ArrayList arrayList4 = wl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            wp9 wp9Var2 = (wp9) hashMap.get(Long.valueOf(wl0Var.a));
            if (wp9Var2 != null && wp9Var2.c == wl0Var.c && wp9Var2.d == wl0Var.d && wp9Var2.e == wl0Var.e && wp9Var2.f == wl0Var.f && wp9Var2.g == wl0Var.i && wp9Var2.h == wl0Var.g) {
                ArrayList arrayList5 = wp9Var2.i;
                ArrayList arrayList6 = wl0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (wp9Var2.j.equals(arrayList4) && Arrays.equals(wp9Var2.b, byteArray)) {
                    wp9VarArr2[i2] = wp9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = wl0Var.a;
            int i4 = wl0Var.c;
            int i5 = wl0Var.d;
            boolean z = wl0Var.e;
            boolean z2 = wl0Var.f;
            boolean z3 = wl0Var.i;
            arrayList = arrayList3;
            v67 v67Var = wl0Var.g;
            if (wl0Var.h != null) {
                arrayList2 = new ArrayList(wl0Var.h);
            } else {
                arrayList2 = null;
            }
            wp9VarArr2[i2] = new wp9(j, byteArray, i4, i5, z, z2, z3, v67Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((kr9) a09Var.b).findFocus();
        if (findFocus instanceof zo9) {
            zo9 zo9Var = (zo9) findFocus;
            int selectionStart = zo9Var.getSelectionStart();
            int selectionEnd = zo9Var.getSelectionEnd();
            tu9 X2 = kr9.X2(zo9Var);
            if (X2 != null && X2.getRow() != null) {
                if (zo9Var == X2.getTitleEditText()) {
                    vp9Var = new vp9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    wu9 q = X2.q(zo9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    vp9Var = new vp9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (zo9Var instanceof fo9) {
                    fo9Var = (fo9) zo9Var;
                } else {
                    ViewParent parent = zo9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof fo9) {
                                fo9Var = (fo9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            fo9Var = null;
                            break;
                        }
                    }
                }
                if (fo9Var != null && fo9Var.getRow() != null) {
                    vp9Var = new vp9(-1, selectionStart, selectionEnd, fo9Var.getRow().a);
                } else {
                    while (zo9Var != 0 && !(zo9Var instanceof gv9)) {
                        ViewParent parent2 = zo9Var.getParent();
                        if (parent2 instanceof View) {
                            zo9Var = (View) parent2;
                        } else {
                            zo9Var = 0;
                        }
                    }
                    if (zo9Var instanceof gv9) {
                        gv9 gv9Var = (gv9) zo9Var;
                        if (gv9Var.getRow() != null) {
                            vp9Var = new vp9(-1, selectionStart, selectionEnd, gv9Var.getRow().a);
                        }
                    }
                }
            }
            return new xp9(wp9VarArr2, vp9Var);
        }
        vp9Var = vp9.e;
        return new xp9(wp9VarArr2, vp9Var);
    }

    public final void c() {
        bm.r(this.g);
        if (this.e && !this.f) {
            xp9 b = b();
            this.e = false;
            xp9 xp9Var = this.d;
            if (xp9Var != null) {
                wp9[] wp9VarArr = xp9Var.a;
                wp9[] wp9VarArr2 = b.a;
                if (wp9VarArr.length == wp9VarArr2.length) {
                    for (int i = 0; i < wp9VarArr.length; i++) {
                        if (wp9VarArr[i] == wp9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            xp9 xp9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(xp9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((kr9) this.a.b).q3.H();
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
        j49 j49Var = this.g;
        bm.r(j49Var);
        bm.g3(j49Var, 800L);
        ((kr9) this.a.b).q3.H();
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
        xp9 xp9Var = (xp9) arrayDeque.removeLast();
        this.d = xp9Var;
        a(xp9Var);
    }

    public final void j() {
        bm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((kr9) this.a.b).q3.H();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        xp9 xp9Var = (xp9) arrayDeque.removeLast();
        this.d = xp9Var;
        a(xp9Var);
    }
}
