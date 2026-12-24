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
public final class wr9 {
    public final oq9 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final j69 g = new j69(this, (byte) 24);
    public vr9 d = b();

    public wr9(oq9 oq9Var) {
        this.a = oq9Var;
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

    public final void a(defpackage.vr9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr9.a(vr9):void");
    }

    public final vr9 b() {
        tr9 tr9Var;
        cq9 cq9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ur9[] ur9VarArr;
        oq9 oq9Var = this.a;
        ArrayList arrayList3 = ((ht9) oq9Var.b).t3;
        HashMap hashMap = new HashMap();
        vr9 vr9Var = this.d;
        if (vr9Var != null) {
            for (ur9 ur9Var : vr9Var.a) {
                hashMap.put(Long.valueOf(ur9Var.a), ur9Var);
            }
        }
        ur9[] ur9VarArr2 = new ur9[arrayList3.size()];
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
            ur9 ur9Var2 = (ur9) hashMap.get(Long.valueOf(vl0Var.a));
            if (ur9Var2 != null && ur9Var2.c == vl0Var.c && ur9Var2.d == vl0Var.d && ur9Var2.e == vl0Var.e && ur9Var2.f == vl0Var.f && ur9Var2.g == vl0Var.i && ur9Var2.h == vl0Var.g) {
                ArrayList arrayList5 = ur9Var2.i;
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
                if (ur9Var2.j.equals(arrayList4) && Arrays.equals(ur9Var2.b, byteArray)) {
                    ur9VarArr2[i2] = ur9Var2;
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
            a87 a87Var = vl0Var.g;
            if (vl0Var.h != null) {
                arrayList2 = new ArrayList(vl0Var.h);
            } else {
                arrayList2 = null;
            }
            ur9VarArr2[i2] = new ur9(j, byteArray, i4, i5, z, z2, z3, a87Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((ht9) oq9Var.b).findFocus();
        if (findFocus instanceof wq9) {
            wq9 wq9Var = (wq9) findFocus;
            int selectionStart = wq9Var.getSelectionStart();
            int selectionEnd = wq9Var.getSelectionEnd();
            qw9 Y2 = ht9.Y2(wq9Var);
            if (Y2 != null && Y2.getRow() != null) {
                if (wq9Var == Y2.getTitleEditText()) {
                    tr9Var = new tr9(0, selectionStart, selectionEnd, Y2.getRow().a);
                } else {
                    tw9 q = Y2.q(wq9Var);
                    if (q != null) {
                        i = Y2.l(q.b);
                    } else {
                        i = -1;
                    }
                    tr9Var = new tr9(i, selectionStart, selectionEnd, Y2.getRow().a);
                }
            } else {
                if (wq9Var instanceof cq9) {
                    cq9Var = (cq9) wq9Var;
                } else {
                    ViewParent parent = wq9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof cq9) {
                                cq9Var = (cq9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            cq9Var = null;
                            break;
                        }
                    }
                }
                if (cq9Var != null && cq9Var.getRow() != null) {
                    tr9Var = new tr9(-1, selectionStart, selectionEnd, cq9Var.getRow().a);
                } else {
                    while (wq9Var != 0 && !(wq9Var instanceof dx9)) {
                        ViewParent parent2 = wq9Var.getParent();
                        if (parent2 instanceof View) {
                            wq9Var = (View) parent2;
                        } else {
                            wq9Var = 0;
                        }
                    }
                    if (wq9Var instanceof dx9) {
                        dx9 dx9Var = (dx9) wq9Var;
                        if (dx9Var.getRow() != null) {
                            tr9Var = new tr9(-1, selectionStart, selectionEnd, dx9Var.getRow().a);
                        }
                    }
                }
            }
            return new vr9(ur9VarArr2, tr9Var);
        }
        tr9Var = tr9.e;
        return new vr9(ur9VarArr2, tr9Var);
    }

    public final void c() {
        bm.r(this.g);
        if (this.e && !this.f) {
            vr9 b = b();
            this.e = false;
            vr9 vr9Var = this.d;
            if (vr9Var != null) {
                ur9[] ur9VarArr = vr9Var.a;
                ur9[] ur9VarArr2 = b.a;
                if (ur9VarArr.length == ur9VarArr2.length) {
                    for (int i = 0; i < ur9VarArr.length; i++) {
                        if (ur9VarArr[i] == ur9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            vr9 vr9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(vr9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((ht9) this.a.b).p3.Z();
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
        j69 j69Var = this.g;
        bm.r(j69Var);
        bm.h3(j69Var, 800L);
        ((ht9) this.a.b).p3.Z();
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
        vr9 vr9Var = (vr9) arrayDeque.removeLast();
        this.d = vr9Var;
        a(vr9Var);
    }

    public final void j() {
        bm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((ht9) this.a.b).p3.Z();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        vr9 vr9Var = (vr9) arrayDeque.removeLast();
        this.d = vr9Var;
        a(vr9Var);
    }
}
