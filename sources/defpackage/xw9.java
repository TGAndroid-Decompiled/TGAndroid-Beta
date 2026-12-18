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
public final class xw9 {
    public final d99 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final bb9 g = new bb9(this, (byte) 26);
    public ww9 d = b();

    public xw9(d99 d99Var) {
        this.a = d99Var;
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

    public final void a(defpackage.ww9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw9.a(ww9):void");
    }

    public final ww9 b() {
        uw9 uw9Var;
        ev9 ev9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        vw9[] vw9VarArr;
        d99 d99Var = this.a;
        ArrayList arrayList3 = ((ky9) d99Var.b).x3;
        HashMap hashMap = new HashMap();
        ww9 ww9Var = this.d;
        if (ww9Var != null) {
            for (vw9 vw9Var : ww9Var.a) {
                hashMap.put(Long.valueOf(vw9Var.a), vw9Var);
            }
        }
        vw9[] vw9VarArr2 = new vw9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            mm0 mm0Var = (mm0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = mm0Var.b;
            ArrayList arrayList4 = mm0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            vw9 vw9Var2 = (vw9) hashMap.get(Long.valueOf(mm0Var.a));
            if (vw9Var2 != null && vw9Var2.c == mm0Var.c && vw9Var2.d == mm0Var.d && vw9Var2.e == mm0Var.e && vw9Var2.f == mm0Var.f && vw9Var2.g == mm0Var.i && vw9Var2.h == mm0Var.g) {
                ArrayList arrayList5 = vw9Var2.i;
                ArrayList arrayList6 = mm0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (vw9Var2.j.equals(arrayList4) && Arrays.equals(vw9Var2.b, byteArray)) {
                    vw9VarArr2[i2] = vw9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = mm0Var.a;
            int i4 = mm0Var.c;
            int i5 = mm0Var.d;
            boolean z = mm0Var.e;
            boolean z2 = mm0Var.f;
            boolean z3 = mm0Var.i;
            arrayList = arrayList3;
            nc7 nc7Var = mm0Var.g;
            if (mm0Var.h != null) {
                arrayList2 = new ArrayList(mm0Var.h);
            } else {
                arrayList2 = null;
            }
            vw9VarArr2[i2] = new vw9(j, byteArray, i4, i5, z, z2, z3, nc7Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((ky9) d99Var.b).findFocus();
        if (findFocus instanceof yv9) {
            yv9 yv9Var = (yv9) findFocus;
            int selectionStart = yv9Var.getSelectionStart();
            int selectionEnd = yv9Var.getSelectionEnd();
            t1a X2 = ky9.X2(yv9Var);
            if (X2 != null && X2.getRow() != null) {
                if (yv9Var == X2.getTitleEditText()) {
                    uw9Var = new uw9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    w1a q = X2.q(yv9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    uw9Var = new uw9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (yv9Var instanceof ev9) {
                    ev9Var = (ev9) yv9Var;
                } else {
                    ViewParent parent = yv9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof ev9) {
                                ev9Var = (ev9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            ev9Var = null;
                            break;
                        }
                    }
                }
                if (ev9Var != null && ev9Var.getRow() != null) {
                    uw9Var = new uw9(-1, selectionStart, selectionEnd, ev9Var.getRow().a);
                } else {
                    while (yv9Var != 0 && !(yv9Var instanceof g2a)) {
                        ViewParent parent2 = yv9Var.getParent();
                        if (parent2 instanceof View) {
                            yv9Var = (View) parent2;
                        } else {
                            yv9Var = 0;
                        }
                    }
                    if (yv9Var instanceof g2a) {
                        g2a g2aVar = (g2a) yv9Var;
                        if (g2aVar.getRow() != null) {
                            uw9Var = new uw9(-1, selectionStart, selectionEnd, g2aVar.getRow().a);
                        }
                    }
                }
            }
            return new ww9(vw9VarArr2, uw9Var);
        }
        uw9Var = uw9.e;
        return new ww9(vw9VarArr2, uw9Var);
    }

    public final void c() {
        cm.r(this.g);
        if (this.e && !this.f) {
            ww9 b = b();
            this.e = false;
            ww9 ww9Var = this.d;
            if (ww9Var != null) {
                vw9[] vw9VarArr = ww9Var.a;
                vw9[] vw9VarArr2 = b.a;
                if (vw9VarArr.length == vw9VarArr2.length) {
                    for (int i = 0; i < vw9VarArr.length; i++) {
                        if (vw9VarArr[i] == vw9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            ww9 ww9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(ww9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((ky9) this.a.b).t3.R();
        }
    }

    public final void d() {
        cm.r(this.g);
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
        bb9 bb9Var = this.g;
        cm.r(bb9Var);
        cm.g3(bb9Var, 800L);
        ((ky9) this.a.b).t3.R();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        cm.r(this.g);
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
        ww9 ww9Var = (ww9) arrayDeque.removeLast();
        this.d = ww9Var;
        a(ww9Var);
    }

    public final void j() {
        cm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((ky9) this.a.b).t3.R();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        ww9 ww9Var = (ww9) arrayDeque.removeLast();
        this.d = ww9Var;
        a(ww9Var);
    }
}
