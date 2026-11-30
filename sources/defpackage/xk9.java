package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xk9 extends hcc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public s72 G3;
    public boolean H3;
    public boolean I3;
    public boolean J3;
    public boolean K3;
    public TL_iv.pageTableCell L3;
    public TL_iv.pageTableCell M3;
    public long N3;
    public float O3;
    public float P3;
    public boolean Q3;
    public kj9 R3;
    public int S3;
    public mi9 T3;
    public final u72 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public mk0 a4;
    public boolean b4;
    public final pk9 c4;
    public final vj9 d4;
    public final qk9 e4;
    public final rk9 f4;
    public final sk9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public mk0 j4;
    public mk0 k4;
    public final tk9 l4;
    public final dk9 m4;
    public final int n3;
    public final ek9 n4;
    public final kqb o3;
    public final fk9 o4;
    public final vk9 p3;
    public final gk9 p4;
    public y57 q3;
    public fo9 q4;
    public boolean r3;
    public gv5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final wj9 u4;
    public final lk9 v3;
    public final hk9 v4;
    public final bpb w3;
    public final t29 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public id9 y4;
    public int z3;
    public int z4;

    public xk9(Context context, int i, kqb kqbVar, vk9 vk9Var) {
        super(context, i, 0, false, new jl8(r2, (byte) 12), new ud9(r2, (byte) 4), null, kqbVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new u72(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new pk9(this);
        this.d4 = new vj9(this);
        this.e4 = new qk9(this);
        this.f4 = new rk9(this);
        this.g4 = new sk9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new tk9(this);
        this.m4 = new dk9(this);
        this.n4 = new ek9(this);
        this.o4 = new fk9(this);
        this.p4 = new gk9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new wj9(this);
        this.v4 = new hk9(this);
        t29 t29Var = new t29(this, (byte) 4);
        this.w4 = t29Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        xk9[] xk9VarArr = {this};
        this.n3 = i;
        this.o3 = kqbVar;
        this.p3 = vk9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        H1(new jl8(this, (byte) 13), false);
        setReorderLongPressEnabled(false);
        C1(true);
        lk9 lk9Var = new lk9(this, vk9Var);
        this.v3 = lk9Var;
        lk9Var.Q(this);
        lk9Var.z0 = this.f3;
        bpb m = lk9Var.m(context);
        this.w3 = m;
        gl.C2(m);
        lk9Var.D = new nk9(this, vk9Var);
        j(new dj1(this, vk9Var, (byte) 11));
        this.R3 = new kj9(t29Var);
    }

    public static boolean A3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !A3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean E3(mk0 mk0Var) {
        if (mk0Var != null && !mk0Var.i && !w3(mk0Var) && (mk0Var.b instanceof TL_iv.pageBlockParagraph) && mk0Var.c == 0 && mk0Var.d == 0 && !mk0Var.e && mk0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void I2(mk0 mk0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            t17 t17Var = mk0Var.g;
            if (t17Var != null && t17Var.b()) {
                TL_iv.PageBlock pageBlock2 = mk0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        mk0Var.b.caption.text = new TL_iv.textEmpty();
                        mk0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(mk0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            t17 t17Var2 = mk0Var.g;
            if (t17Var2 != null && t17Var2.b()) {
                TL_iv.PageBlock pageBlock3 = mk0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        mk0Var.b.caption.text = new TL_iv.textEmpty();
                        mk0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(mk0Var.b);
                }
            }
        } else {
            boolean A3 = A3(pageBlock);
            TL_iv.PageBlock pageBlock4 = mk0Var.b;
            if (A3) {
                ArrayList f3 = f3(pageBlock4);
                List Q3 = Q3(mk0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; f3 != null && i3 < f3.size() && i3 < Q3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) f3.get(i3);
                    if (((t17) Q3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            sh9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (mk0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = mk0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = mk0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    sh9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                t17 t17Var3 = mk0Var.g;
                if (t17Var3 != null && t17Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = mk0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            mk0Var.b.caption.text = new TL_iv.textEmpty();
                            mk0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(mk0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                t17 t17Var4 = mk0Var.g;
                if (t17Var4 != null && (document = t17Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (t17Var4 != null && t17Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = mk0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        sh9.d(pageBlock7);
                        arrayList.add(mk0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = ol9.N;
                if (pageblockmap.geo instanceof TLRPC.TL_geoPoint) {
                    if (pageblockmap.caption == null) {
                        TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                        pageblockmap.caption = pageCaption;
                        pageCaption.text = new TL_iv.textEmpty();
                        pageblockmap.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(pageblockmap);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMath) {
                if (!TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock4).source)) {
                    arrayList.add(mk0Var.b);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                if (pageblocktable.rows != null) {
                    for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
                        TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i5);
                        if (pagetablerow.cells != null) {
                            for (int i6 = 0; i6 < pagetablerow.cells.size(); i6++) {
                                TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i6);
                                if (pagetablecell.text == null) {
                                    plb.c(pagetablecell, "");
                                } else {
                                    pagetablecell.flags |= 128;
                                }
                                int i7 = pagetablecell.colspan;
                                int i8 = pagetablecell.flags;
                                if (i7 > 1) {
                                    i = i8 | 2;
                                } else {
                                    i = i8 & (-3);
                                }
                                pagetablecell.flags = i;
                                if (pagetablecell.rowspan > 1) {
                                    i2 = i | 4;
                                } else {
                                    i2 = i & (-5);
                                }
                                pagetablecell.flags = i2;
                            }
                        }
                    }
                }
                if (U4(pageblocktable)) {
                    arrayList.add(pageblocktable);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockButtonRow) {
                TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock4;
                ArrayList<TL_keyboard.PageButton> arrayList3 = pageblockbuttonrow.buttons;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    arrayList.add(pageblockbuttonrow);
                }
            } else {
                arrayList.add(pageBlock4);
            }
        }
    }

    public static boolean J2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void K2(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
        }
    }

    public static void M2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            R1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            mk0 mk0Var = new mk0(pageBlock, i, i2);
                            mk0Var.e = z2;
                            mk0Var.f = z3;
                            arrayList.add(mk0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new mk0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        R1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    N2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            R1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock M3(mk0 mk0Var, t17 t17Var) {
        int i;
        boolean A3 = A3(mk0Var.b);
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (A3) {
            ArrayList f3 = f3(pageBlock);
            ArrayList arrayList = mk0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(t17Var);
            } else {
                i = -1;
            }
            if (i >= 0 && f3 != null && i < f3.size()) {
                return (TL_iv.PageBlock) f3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void N2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
            ArrayList<TL_iv.PageListOrderedItem> arrayList2 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
            int size = arrayList2.size();
            int i3 = 1;
            while (i2 < size) {
                TL_iv.PageListOrderedItem pageListOrderedItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListOrderedItem pageListOrderedItem2 = pageListOrderedItem;
                if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                    R1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    M2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                    i3 = i4;
                }
                i3++;
            }
            return;
        }
        ArrayList<TL_iv.PageListItem> arrayList3 = ((TL_iv.pageBlockList) pageBlock).items;
        int size2 = arrayList3.size();
        while (i2 < size2) {
            TL_iv.PageListItem pageListItem = arrayList3.get(i2);
            i2++;
            TL_iv.PageListItem pageListItem2 = pageListItem;
            if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                R1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                M2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void N3(defpackage.xk9[] r20, java.util.ArrayList r21, defpackage.ccc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.N3(xk9[], java.util.ArrayList, ccc):void");
    }

    public static List Q3(mk0 mk0Var) {
        if (mk0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (A3(mk0Var.b)) {
            ArrayList arrayList = mk0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        t17 t17Var = mk0Var.g;
        if (t17Var != null) {
            return Collections.singletonList(t17Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void R1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        mk0 mk0Var = new mk0(pageblockparagraph, i, i2);
        mk0Var.e = z;
        mk0Var.f = z2;
        arrayList.add(mk0Var);
    }

    public static mi9 R3(View view) {
        if (view instanceof so9) {
            return ((so9) view).getEditText();
        }
        if (view instanceof th9) {
            return ((th9) view).getCaptionEditText();
        }
        if (view instanceof ai9) {
            return ((ai9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock S3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return new TL_iv.pageBlockHeading1();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return new TL_iv.pageBlockHeading2();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return new TL_iv.pageBlockHeading3();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return new TL_iv.pageBlockHeading4();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return new TL_iv.pageBlockHeading5();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return new TL_iv.pageBlockHeading6();
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return new TL_iv.pageBlockBlockquote();
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return new TL_iv.pageBlockPullquote();
        }
        if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
            TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
            pageblockpreformatted.language = ((TL_iv.pageBlockPreformatted) pageBlock).language;
            return pageblockpreformatted;
        } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
            return new TL_iv.pageBlockFooter();
        } else {
            return new TL_iv.pageBlockParagraph();
        }
    }

    public static fo9 T2(mi9 mi9Var) {
        for (ViewParent parent = mi9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof fo9) {
                return (fo9) parent;
            }
        }
        return null;
    }

    public static t17 T3(rp6 rp6Var, String str) {
        boolean z;
        int i;
        t17 t17Var = new t17();
        t17Var.b = rp6Var.b;
        t17Var.e = str;
        t17Var.j = rp6Var.F;
        t17Var.k = rp6Var.G;
        String str2 = rp6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = rp6Var.J;
        }
        t17Var.l = i;
        if (!z) {
            i2 = rp6Var.K;
        }
        t17Var.m = i2;
        t17Var.a = (byte) 1;
        t17Var.f = 0.0f;
        return t17Var;
    }

    public static boolean U4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(uo9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!plb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void V2(ArrayList arrayList, ArrayList arrayList2, Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                        if (pageblockdetails.title == null) {
                            pageblockdetails.title = new TL_iv.textEmpty();
                        }
                        arrayList.add(new mk0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        V2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        mk0 mk0Var = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                        mk0Var.i = true;
                        arrayList.add(mk0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = wh9.a();
                        V2(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((mk0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new mk0(pageBlock, 0, 0));
                    }
                } else {
                    N2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout V4(fo9 fo9Var, boolean z) {
        int i;
        io9 m;
        plb model = fo9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : fo9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (plb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = fo9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return fo9Var;
    }

    public static ArrayList W2(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        V2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList f3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] h5(fo9 fo9Var) {
        int i;
        int i2;
        plb plbVar = fo9Var.G;
        if (plbVar != null) {
            i = plbVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            mi9 n = fo9Var.n(i);
            if (n != null) {
                i2 = n.length();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                return new int[]{i, i2};
            }
            i--;
        }
        return null;
    }

    public static boolean k3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !C3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean k4(mi9 mi9Var, float f, float f2) {
        int[] iArr;
        if (mi9Var != null && mi9Var.getVisibility() == 0) {
            mi9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= mi9Var.getWidth() && f4 <= mi9Var.getHeight()) {
                int offsetForPosition = mi9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                mi9Var.P();
                mi9Var.setSelection(Math.max(0, Math.min(offsetForPosition, mi9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int o4(int i, mk0 mk0Var, boolean z) {
        int i2;
        if (mk0Var == null) {
            return gl.M(2.0f);
        }
        if (z) {
            i2 = mk0Var.l;
        } else {
            i2 = mk0Var.m;
        }
        int size = mk0Var.k.size() - i2;
        return ck9.y(16.0f, Math.max(0, i - size), gl.M(2.0f));
    }

    public static int p4(mk0 mk0Var, mk0 mk0Var2) {
        ArrayList arrayList = mk0Var.k;
        int i = 0;
        if (mk0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = mk0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                ((so9) childAt).setLocked(z);
            } else if (childAt instanceof fo9) {
                ((fo9) childAt).setLocked(z);
            } else if (childAt instanceof th9) {
                ((th9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof ai9) {
                ((ai9) childAt).setLocked(z);
            } else if (childAt instanceof ei9) {
                childAt.invalidate();
            }
        }
    }

    public static boolean u3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public static int v2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        if (i != 32768) {
            return 4;
        }
        return 16388;
    }

    public static boolean w3(mk0 mk0Var) {
        if (mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean y3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || D3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !so9.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean z3(TL_iv.PageBlock pageBlock) {
        if (!D3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public final ArrayList A2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                for (t17 t17Var : Q3((mk0) arrayList2.get(i))) {
                    if (t17Var.b() && (photo = t17Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(t17Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList A4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mk0 mk0Var = (mk0) obj;
            boolean A3 = A3(mk0Var.b);
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (A3) {
                ArrayList f3 = f3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (f3 != null) {
                    int size2 = f3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = f3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        t17 y4 = y4(pageBlock2);
                        if (y4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(y4);
                        }
                    }
                    f3.clear();
                    f3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    mk0Var.h = arrayList4;
                    arrayList2.add(mk0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(mk0Var);
            } else {
                t17 y42 = y4(pageBlock);
                if (y42 != null) {
                    mk0Var.g = y42;
                    arrayList2.add(mk0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void B2() {
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = cm9.g(arrayList);
        F2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        V2(arrayList, cm9.b(g), hashMap);
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.onContentChanged();
            vk9Var.R();
        }
    }

    public final void B4(int i, int i2, int i3) {
        mi9 editText;
        if (i >= 0) {
            View m = this.f3.m(i);
            if (m instanceof so9) {
                so9 so9Var = (so9) m;
                if (i2 == 1 && so9Var.l()) {
                    editText = so9Var.getAuthorEditText();
                } else {
                    editText = so9Var.getEditText();
                }
                editText.P();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof fo9) {
                fo9 fo9Var = (fo9) m;
                mi9 n = fo9Var.n(i2);
                if (n == null) {
                    n = fo9Var.n(0);
                }
                if (n != null) {
                    n.P();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof th9) {
                mi9 captionEditText = ((th9) m).getCaptionEditText();
                captionEditText.P();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final mk0 C2() {
        int i;
        mk0 D4;
        mk0 P2 = P2();
        if (P2 != null) {
            return P2;
        }
        lk9 lk9Var = this.v3;
        if (lk9Var != null && (i = lk9Var.p0) >= 0 && (D4 = D4(i)) != null) {
            return D4;
        }
        return null;
    }

    public final void C4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jh9) {
                jh9 jh9Var = (jh9) childAt;
                jh9Var.b.a(jh9Var.a, new ud9(jh9Var, (byte) 1));
            }
        }
        invalidate();
    }

    public final void D2() {
        ArrayList arrayList;
        lk9 lk9Var = this.v3;
        int i = lk9Var.p0;
        int i2 = lk9Var.r0;
        int i3 = lk9Var.s0;
        if (!V1(i, i2, i3, lk9Var.u0, new String[]{""})) {
            if (i > i3) {
                i3 = i;
                i = i3;
            }
            ArrayList arrayList2 = new ArrayList();
            int max = Math.max(0, i);
            while (true) {
                arrayList = this.t3;
                if (max > i3) {
                    break;
                }
                ArrayList arrayList3 = this.x4;
                if (max >= arrayList3.size()) {
                    break;
                }
                mk0 mk0Var = (mk0) arrayList3.get(max);
                if (mk0Var.t == 0 && arrayList.indexOf(mk0Var) >= 0) {
                    arrayList2.add(mk0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.u3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((mk0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                w2();
                V3();
                w4();
                lk9Var.e(false);
                this.g3.O(false);
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                post(new rj9(this, (mk0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final mk0 D4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                return (mk0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean E2() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            lk9Var.e(false);
            return true;
        } else if (this.q4 == null) {
            return false;
        } else {
            L2();
            return true;
        }
    }

    public final void E4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new mk0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void F2() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null) {
            lk9Var.e(true);
        }
        L2();
        m3();
        IdentityHashMap identityHashMap = this.h4;
        for (am9 am9Var : identityHashMap.values()) {
            am9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        for (wl9 wl9Var : identityHashMap2.values()) {
            wl9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean F3() {
        int i;
        mk0 D4;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0 && i >= 0 && i < this.x4.size() && lk9Var.q0 == 1 && lk9Var.t0 == 1 && (D4 = D4(i)) != null && so9.n(D4.b)) {
            return true;
        }
        return false;
    }

    public final View F4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override
    public final boolean G1() {
        return this.b4;
    }

    public final int G2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (w3((mk0) arrayList.get(i3))) {
                i2++;
            } else if (((mk0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean G3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    mk0 mk0Var = (mk0) arrayList.get(i);
                    if (!mk0Var.i && !w3(mk0Var)) {
                        if (!mk0Var.k.isEmpty() || so9.n(mk0Var.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final int[] G4() {
        int i;
        ArrayList arrayList = this.t3;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            int indexOf = arrayList.indexOf(D4(lk9Var.p0));
            int indexOf2 = arrayList.indexOf(D4(lk9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        mk0 P2 = P2();
        if (P2 != null) {
            i = arrayList.indexOf(P2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final mi9 H2(int i) {
        if (!w3(D4(i))) {
            return null;
        }
        View F4 = F4(i);
        if (!(F4 instanceof ai9)) {
            return null;
        }
        return ((ai9) F4).getEditText();
    }

    public final boolean H3() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            int i = lk9Var.p0;
            int i2 = lk9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    mk0 D4 = D4(i);
                    if (D4 != null) {
                        if (B3(D4.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final boolean H4() {
        int i;
        int i2;
        int i3;
        int i4;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            if (K3()) {
                int i5 = lk9Var.p0;
                int i6 = lk9Var.q0;
                int i7 = lk9Var.t0;
                int i8 = lk9Var.r0;
                int i9 = lk9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    mi9 T4 = T4(i5, i10);
                    if (T4 != null) {
                        int length = T4.length();
                        if (i10 == i6) {
                            i3 = i8;
                        } else {
                            i3 = 0;
                        }
                        if (i10 == i7) {
                            i4 = i9;
                        } else {
                            i4 = length;
                        }
                        if (i6 == i7) {
                            i3 = Math.min(i8, i9);
                            i4 = Math.max(i8, i9);
                        }
                        if (Math.max(0, Math.min(i3, length)) < Math.max(0, Math.min(i4, length))) {
                            return true;
                        }
                    }
                }
            } else if (x3()) {
                mi9 H2 = H2(lk9Var.p0);
                if (H2 != null && Math.max(0, Math.min(Math.min(lk9Var.r0, lk9Var.u0), H2.length())) < Math.max(0, Math.min(Math.max(lk9Var.r0, lk9Var.u0), H2.length()))) {
                    return true;
                }
            } else if (v3()) {
                mi9 r2 = r2(lk9Var.p0);
                if (r2 != null) {
                    int i11 = lk9Var.r0;
                    int i12 = lk9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), r2.length())) < Math.max(0, Math.min(Math.max(i11, i12), r2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean F3 = F3();
                int i13 = lk9Var.p0;
                if (F3) {
                    mi9 n4 = n4(i13);
                    if (n4 != null) {
                        int i14 = lk9Var.r0;
                        int i15 = lk9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), n4.length())) < Math.max(0, Math.min(Math.max(i14, i15), n4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = lk9Var.s0;
                    int i17 = lk9Var.r0;
                    int i18 = lk9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.x4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            mk0 D4 = D4(i19);
                            if (D4 != null) {
                                if (D4.t == 0) {
                                    TL_iv.PageBlock pageBlock = D4.b;
                                    if (!z3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int g2 = g2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = g2;
                                }
                                if (Math.max(0, Math.min(i, g2)) < Math.max(0, Math.min(i2, g2))) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void I1() {
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.u();
        }
    }

    public final boolean I3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.I3(int, int, int, int, int):boolean");
    }

    public final int[] I4() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null) {
            int i = lk9Var.p0;
            int i2 = lk9Var.s0;
            if (i >= 0 && i2 >= 0) {
                mk0 D4 = D4(i);
                mk0 D42 = D4(i2);
                if (D4 != null && D42 != null) {
                    ArrayList arrayList = this.t3;
                    int indexOf = arrayList.indexOf(D4);
                    int indexOf2 = arrayList.indexOf(D42);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        if (indexOf > indexOf2) {
                            indexOf = indexOf2;
                            indexOf2 = indexOf;
                        }
                        return new int[]{indexOf, indexOf2};
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void J1() {
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.L();
        }
        C4();
    }

    public final boolean J3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            mi9 T4 = T4(i2, i9);
            if (T4 != null) {
                int length = T4.length();
                if (i9 == i3) {
                    i7 = i4;
                } else {
                    i7 = 0;
                }
                if (i9 == i5) {
                    i8 = i6;
                } else {
                    i8 = length;
                }
                if (i3 == i5) {
                    i7 = Math.min(i4, i6);
                    i8 = Math.max(i4, i6);
                }
                int max = Math.max(0, Math.min(i7, length));
                int max2 = Math.max(0, Math.min(i8, length));
                if (max >= max2) {
                    continue;
                } else if ((T4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void J4(mi9 mi9Var) {
        mi9Var.d2 = this.r3;
        mi9Var.D(new s72(this, (byte) 4));
    }

    @Override
    public final void K1(na9 na9Var) {
        vk9 vk9Var = this.p3;
        if (vk9Var != null && na9Var != null) {
            View view = na9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.b4 = vk9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean K3() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            int i = lk9Var.p0;
            int i2 = lk9Var.s0;
            mk0 D4 = D4(i);
            if (i == i2 && D4 != null && (D4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K4(defpackage.fo9 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.K4(fo9):void");
    }

    @Override
    public final void L1(na9 na9Var) {
        mk0 mk0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (mk0Var != null) {
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            v4(mk0Var);
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            vk9 vk9Var = this.p3;
            if (vk9Var != null) {
                vk9Var.onContentChanged();
            }
        } else if (na9Var != null) {
            View view = na9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void L2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        gv5 gv5Var = this.r4;
        if (gv5Var != null) {
            this.r4 = null;
            gv5Var.v();
        }
        fo9 fo9Var = this.q4;
        if (fo9Var != null) {
            LinkedHashSet linkedHashSet = fo9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                fo9Var.w.invalidate();
                fo9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean L3() {
        gr grVar = ce7.s1(this.n3).l4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += Q3((mk0) arrayList.get(i)).size();
            i++;
        }
        ArrayList Y2 = Y2();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = Y2.size() + obj.b;
        for (int i3 = 0; i3 < Y2.size(); i3++) {
            lj9.b((TL_iv.PageBlock) Y2.get(i3), 1, obj);
        }
        if (obj.a > grVar.g0.f() || obj.b > grVar.h0.f() || obj.c > grVar.i0.f() || obj.d > grVar.j0.f() || obj.e > grVar.k0.f()) {
            return false;
        }
        return true;
    }

    public final so9 L4() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            int i = lk9Var.p0;
            int i2 = lk9Var.s0;
            mk0 D4 = D4(i);
            if (i == i2 && D4 != null && z3(D4.b)) {
                return t2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void M1(na9 na9Var) {
        int b;
        tac G;
        mk0 mk0Var = null;
        if (na9Var != null && (b = na9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof mk0) {
                mk0Var = (mk0) obj;
            }
        }
        this.a4 = mk0Var;
        this.b4 = false;
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.h();
        }
    }

    public final Editable M4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (w3(D4(i))) {
                mi9 H2 = H2(i);
                if (H2 != null) {
                    return H2.getText();
                }
                return null;
            } else if (F3()) {
                mi9 n4 = n4(i);
                if (n4 != null) {
                    return n4.getText();
                }
                return null;
            } else {
                mk0 D4 = D4(i);
                if (D4 != null && z3(D4.b)) {
                    int g2 = g2(i);
                    if (ck9.g(i2, i4, g2, 0) < uv6.A(i2, i4, g2, 0)) {
                        so9 t2 = t2(i);
                        if (t2 != null) {
                            return t2.getEditText().getText();
                        }
                        return so9.z(D4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock N4(defpackage.mk0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.N4(mk0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final mi9 O2() {
        View findFocus = findFocus();
        if (findFocus instanceof mi9) {
            return (mi9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                return ((so9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] O3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 < size) {
                int length = so9.y(((mk0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, so9.y(((mk0) this.V3.get(size2)).b).length()};
            }
        }
    }

    public final boolean O4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.O4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean P1(mk0 mk0Var, mk0 mk0Var2, int i) {
        float f;
        if (z3(mk0Var.b)) {
            TL_iv.PageBlock pageBlock = mk0Var2.b;
            ArrayList arrayList = mk0Var2.k;
            if (z3(pageBlock)) {
                View F1 = F1(mk0Var2);
                if (F1 instanceof so9) {
                    mi9 editText = ((so9) F1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = so9.z(mk0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (B3(mk0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = yv3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        so9.b(mk0Var.b, editText.getText());
                        mk0Var2.b = mk0Var.b;
                        mk0Var2.c = mk0Var.c;
                        mk0Var2.d = mk0Var.d;
                        mk0Var2.e = mk0Var.e;
                        mk0Var2.f = mk0Var.f;
                        arrayList.clear();
                        arrayList.addAll(mk0Var.k);
                        this.t3.remove(i - 1);
                        w2();
                        w4();
                        f5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final mk0 P2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                if (so9Var.getEditText().isFocused() || (so9Var.l() && so9Var.h.isFocused())) {
                    return so9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int P3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 < arrayList.size()) {
                mk0 mk0Var = (mk0) arrayList.get(i3);
                if (w3(mk0Var)) {
                    i2++;
                } else if (mk0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void P4(View view) {
        na9 U;
        int b;
        if (view != null && this.h3 != null && this.k3 && (U = U(view)) != null && (b = U.b()) >= 0 && this.g3.H(b) >= 0) {
            this.I3 = true;
            lk9 lk9Var = this.v3;
            if (lk9Var.w()) {
                lk9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.h3.s(U);
        }
    }

    public final void Q1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.Q1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final fo9 Q2() {
        View findFocus = findFocus();
        if (findFocus instanceof mi9) {
            return T2((mi9) findFocus);
        }
        return null;
    }

    public final void Q4(mk0 mk0Var, t17 t17Var, rp6 rp6Var) {
        float f;
        am9 am9Var = (am9) this.h4.remove(t17Var);
        if (am9Var != null) {
            am9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        wl9 wl9Var = (wl9) identityHashMap.remove(t17Var);
        if (wl9Var != null) {
            wl9Var.a();
        }
        t17Var.a = (byte) 1;
        t17Var.f = 0.0f;
        wl9 wl9Var2 = new wl9(this.n3, rp6Var, new zm3((ViewGroup) this, (Object) t17Var, (Object) mk0Var, (byte) 28));
        identityHashMap.put(t17Var, wl9Var2);
        if (!wl9Var2.f && !wl9Var2.h && !wl9Var2.n) {
            wl9Var2.f = true;
            int i = rp6Var.F;
            String str = rp6Var.I;
            int i2 = rp6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            fhc fhcVar = null;
            r9 = null;
            ArrayList arrayList = null;
            fhcVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = rp6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                fhc fhcVar2 = new fhc();
                fhcVar2.a = 0L;
                fhcVar2.d = 0.0f;
                long j = 3000;
                fhcVar2.b = Math.min(3000L, rp6Var.t);
                while (true) {
                    long j2 = fhcVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            fhcVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        fhcVar2.b = 3000L;
                        break;
                    }
                }
                fhcVar2.e = (float) j;
                fhcVar2.f = 1;
                fhcVar2.g = 0;
                fhcVar2.o = str;
                fhcVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                fhcVar2.r = j;
                fhcVar2.n = 30;
                fhcVar2.v = j;
                fhcVar2.A = rp6Var.o;
                String str2 = rp6Var.k;
                if (str2 != null) {
                    fhcVar2.B = str2;
                    ArrayList arrayList2 = rp6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = rp6Var.q;
                    }
                    fhcVar2.G = arrayList;
                } else {
                    fhcVar2.B = rp6Var.j;
                    fhcVar2.G = rp6Var.p;
                }
                fhcVar2.I = true;
                jp6 jp6Var = rp6Var.A;
                if (jp6Var != null) {
                    int i5 = jp6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * jp6Var.e);
                    i2 = (int) (i2 * jp6Var.f);
                }
                float f2 = i;
                float f3 = i2;
                float max = Math.max(f2 / 854.0f, f3 / 854.0f);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                int i7 = (int) (f2 / max);
                int i8 = (int) (f3 / max);
                if (i7 % 16 != 0) {
                    i7 = Math.max(1, Math.round(i7 / 16.0f)) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = Math.max(1, Math.round(i8 / 16.0f)) << 4;
                }
                fhcVar2.k = i7;
                fhcVar2.h = i7;
                fhcVar2.l = i8;
                fhcVar2.i = i8;
                fhcVar2.m = -1;
                fhcVar2.t = true;
                fhcVar2.c = 0L;
                fhcVar = fhcVar2;
            }
            wl9Var2.d = fhcVar;
            if (fhcVar != null && fhcVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(tc4.A(4), "rich_anim_" + kha.p() + ".mp4").getAbsolutePath();
                wl9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                y57 y57Var = new y57(wl9Var2.a, tL_message, null, false, false);
                wl9Var2.c = y57Var;
                y57Var.r0 = wl9Var2.d;
                ep7 f4 = ep7.f(wl9Var2.a);
                f4.a(wl9Var2, ep7.a2);
                f4.a(wl9Var2, ep7.b2);
                f4.a(wl9Var2, ep7.c2);
                MediaController.z().k0(wl9Var2.c, false, false, false);
                return;
            }
            wl9Var2.b();
        }
    }

    public final TLRPC.Document R2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.t3.size(); i3++) {
            for (t17 t17Var : Q3((mk0) this.t3.get(i3))) {
                if (t17Var != null && (document = t17Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.s3;
        if (richMessage != null && (arrayList = richMessage.documents) != null) {
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.Document document3 = arrayList.get(i2);
                i2++;
                TLRPC.Document document4 = document3;
                if (document4 != null && document4.id == j) {
                    return document4;
                }
            }
        }
        HashMap hashMap = vl9.a;
        synchronized (vl9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) vl9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void R4(mk0 mk0Var, t17 t17Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        am9 am9Var = (am9) identityHashMap.remove(t17Var);
        if (am9Var != null) {
            am9Var.b();
        }
        am9 am9Var2 = new am9(this.n3, str, z, i, i2, i3, new kk9(this, t17Var, mk0Var));
        identityHashMap.put(t17Var, am9Var2);
        am9Var2.d();
    }

    public final void S1(mk0 mk0Var, rp6 rp6Var) {
        TL_iv.PageBlock pageblockvideo;
        xk9 xk9Var;
        if (mk0Var != null && C3(mk0Var.b)) {
            String str = rp6Var.h;
            if (str == null) {
                str = rp6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                t17 T3 = T3(rp6Var, str2);
                boolean c = wl9.c(rp6Var);
                if (!rp6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (A3(mk0Var.b)) {
                    f3(mk0Var.b).add(pageblockvideo);
                    ArrayList arrayList = mk0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        mk0Var.h = arrayList;
                    }
                    arrayList.add(T3);
                } else {
                    t17 t17Var = mk0Var.g;
                    if (t17Var != null && t17Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = mk0Var.b.caption;
                        sh9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(mk0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        mk0Var.h = arrayList3;
                        arrayList3.add(mk0Var.g);
                        mk0Var.h.add(T3);
                        mk0Var.g = null;
                        mk0Var.b = pageblockcollage;
                    } else {
                        mk0Var.b = pageblockvideo;
                        mk0Var.g = T3;
                    }
                }
                this.g3.O(false);
                r4(mk0Var);
                if (c) {
                    Q4(mk0Var, T3, rp6Var);
                    xk9Var = this;
                } else {
                    xk9Var = this;
                    xk9Var.R4(mk0Var, T3, str2, rp6Var.b, rp6Var.F, rp6Var.G, rp6Var.E);
                }
                kj9 kj9Var2 = xk9Var.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                xk9Var.p3.onContentChanged();
            }
        }
    }

    public final int S2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            if (!mk0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    mk0 mk0Var2 = (mk0) arrayList.get(i5);
                    if (w3(mk0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) mk0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (mk0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (!D3(pageBlock) || k3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
                        return i;
                    }
                } else {
                    continue;
                }
            }
            i += i2;
        }
        return -1;
    }

    public final Editable S4(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            return ((so9) F1).getEditText().getText();
        }
        return so9.z(mk0Var.b);
    }

    public final void T1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_iv.RichMessage richMessage2 = this.s3;
            if (richMessage2 == null) {
                this.s3 = richMessage;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
                if (arrayList2 != null) {
                    richMessage2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
                if (arrayList3 != null) {
                    this.s3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            V2(arrayList4, richMessage.blocks, this.u3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    z4((mk0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.t3;
                int size = arrayList5.size();
                mk0 P2 = P2();
                if (P2 != null && (indexOf = arrayList5.indexOf(P2)) >= 0) {
                    TL_iv.PageBlock pageBlock = P2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && so9.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                V3();
                w4();
                this.g3.O(false);
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                vk9 vk9Var = this.p3;
                if (vk9Var != null) {
                    vk9Var.onContentChanged();
                }
            }
        }
    }

    public final mi9 T4(int i, int i2) {
        View F4 = F4(i);
        if (!(F4 instanceof fo9)) {
            return null;
        }
        return ((fo9) F4).n(i2);
    }

    public final mk0 U1(mk0 mk0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            mk0 mk0Var2 = (mk0) arrayList.get(i2);
            if (mk0Var2.t != 0) {
                return mk0Var2;
            }
            return null;
        }
        return null;
    }

    public final void U2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                so9Var.f.K();
                so9Var.h.K();
            } else if (childAt instanceof th9) {
                ((th9) childAt).getCaptionEditText().K();
            } else if (childAt instanceof ai9) {
                ((ai9) childAt).getEditText().K();
            }
        }
    }

    public final mk0 U3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                mk0 mk0Var = (mk0) arrayList.get(i);
                if (!mk0Var.i) {
                    if (mk0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = mk0Var.b;
                        if (D3(pageBlock) && !k3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return mk0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean V1(int r22, int r23, int r24, int r25, java.lang.String[] r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.V1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void V3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                mk0 mk0Var = (mk0) arrayList.get(i);
                if (!mk0Var.k.isEmpty() && so9.n(mk0Var.b)) {
                    long a = wh9.a();
                    TL_iv.RichText h = so9.h(mk0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.u3.put(Long.valueOf(a), h);
                    }
                    mk0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = mk0Var.b.text;
                    mk0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void W1() {
        so9 so9Var;
        mk0 mk0Var;
        po9 po9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof so9) && (mk0Var = (so9Var = (so9) childAt).y) != null && (po9Var = so9Var.E) != null) {
                so9Var.d(mk0Var, po9Var, so9Var.F);
            }
        }
    }

    public final void W3(mk0 mk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf < 0) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        mk0Var2.k.addAll(mk0Var.k);
        arrayList.add(indexOf + 1, mk0Var2);
        w4();
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        post(new rj9(this, mk0Var2, (byte) 24));
    }

    public final void W4() {
        boolean z;
        int[] G4 = G4();
        if (G4 != null) {
            int i = G4[0];
            int i2 = G4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 < arrayList.size() && i <= i2) {
                    kj9 kj9Var = this.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    if (G3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            mk0 mk0Var = (mk0) arrayList.get(i3);
                            boolean z2 = mk0Var.i;
                            ArrayList arrayList2 = mk0Var.k;
                            if (!z2 && !w3(mk0Var)) {
                                if (so9.n(mk0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = mk0Var.b.text;
                                    mk0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    me4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = wh9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            mk0 mk0Var2 = (mk0) arrayList.get(i4);
                            boolean z3 = mk0Var2.i;
                            ArrayList arrayList3 = mk0Var2.k;
                            if (!z3 && !w3(mk0Var2)) {
                                if (so9.n(mk0Var2.b)) {
                                    long a2 = wh9.a();
                                    TL_iv.RichText h = so9.h(mk0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.u3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = mk0Var2.b.text;
                                    mk0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    w2();
                    V3();
                    w4();
                    lk9 lk9Var = this.v3;
                    if (lk9Var != null && lk9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mk0 mk0Var3 = (mk0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    mk0 mk0Var4 = (mk0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.g3.O(false);
                    kj9 kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                    if (z) {
                        post(new a88(this, mk0Var3, mk0Var4, (byte) 27));
                    } else {
                        post(new rj9(this, mk0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean X1(int i, int i2) {
        lk9 lk9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] O3 = O3(max);
            int[] O32 = O3(max2);
            mk0 mk0Var = (mk0) this.V3.get(O3[0]);
            if (O3[0] != O32[0] && max != max2) {
                View F1 = F1(mk0Var);
                View F12 = F1(this.V3.get(O32[0]));
                if ((F1 instanceof so9) && (F12 instanceof so9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        lk9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        lk9Var.W(i3, so9.y(((mk0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    so9 so9Var = (so9) F1;
                    int length = so9Var.getEditText().length();
                    if (O3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!lk9Var.i0(so9Var, 0, O3[1], length)) {
                        so9Var.A();
                        return true;
                    }
                    lk9Var.a0(0, O32[1], (so9) F12);
                    return true;
                }
            } else {
                View F13 = F1(mk0Var);
                if (F13 instanceof so9) {
                    so9 so9Var2 = (so9) F13;
                    so9Var2.A();
                    mi9 editText = so9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(O3[1], length2), Math.min(O32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList X2(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        xk9 xk9Var;
        int i4;
        int i5;
        xk9 xk9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            mk0 mk0Var = (mk0) arrayList2.get(i6);
            boolean z3 = mk0Var.i;
            ArrayList arrayList3 = mk0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    mk0 mk0Var2 = (mk0) arrayList2.get(i7);
                    if (mk0Var2.k.size() <= i3 || ((Long) mk0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> X2 = this.X2(i6, i7, i3 + 1, true);
                if (X2.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (X2.size() == 1 && (X2.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (X2.get(0).text != null) {
                            textempty = X2.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = X2;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (w3(mk0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int P3 = this.P3(i6);
                pageblockdetails.blocks = this.X2(i6 + 1, Math.min(P3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = P3 + 1;
            } else {
                int i8 = mk0Var.c;
                if (i8 <= 0) {
                    I2(mk0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    xk9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (mk0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        xk9Var = this;
                    } else {
                        z2 = false;
                        xk9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock i22 = xk9Var.i2(i6, i8, i4, i5, z2, iArr);
                    xk9Var2 = xk9Var;
                    if (i22 != null) {
                        arrayList.add(i22);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = xk9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && y3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && y3((TL_iv.PageBlock) b00.g(1, arrayList))) {
                me4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean X3(defpackage.mk0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.X3(mk0, boolean):boolean");
    }

    public final void X4(defpackage.mk0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.X4(mk0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    public final void Y1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ArrayList arrayList6 = this.t3;
            if (i8 < arrayList6.size()) {
                mk0 mk0Var = (mk0) arrayList6.get(i8);
                ArrayList arrayList7 = mk0Var.j;
                ArrayList arrayList8 = mk0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (mk0Var.i) {
                    if (!arrayList.isEmpty()) {
                        me4.v(1, arrayList);
                    }
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                    i6 = i7;
                } else {
                    for (int i10 = i7; i10 < arrayList8.size(); i10++) {
                        ((Long) arrayList8.get(i10)).getClass();
                        arrayList7.add(new Object());
                    }
                    for (int i11 = i7; i11 < arrayList.size(); i11++) {
                        arrayList7.add((wh9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, mk0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (mk0Var.d > 0) {
                            i = 1;
                        } else {
                            i = i7;
                        }
                        while (arrayList2.size() > max) {
                            arrayList2.remove(arrayList2.size() - 1);
                            arrayList3.remove(arrayList3.size() - 1);
                            arrayList4.remove(arrayList4.size() - 1);
                            arrayList5.remove(arrayList5.size() - 1);
                        }
                        int i12 = 1;
                        while (i12 <= max) {
                            int i13 = i12 - 1;
                            if (i12 == max) {
                                i3 = i7;
                                i2 = i9;
                            } else {
                                i2 = i7;
                                i3 = i2;
                            }
                            if (i13 < arrayList2.size()) {
                                i4 = i9;
                            } else {
                                i4 = i3;
                            }
                            if (i4 != 0 && i2 != 0) {
                                i5 = i9;
                                if (((Boolean) arrayList3.get(i13)).booleanValue() != i) {
                                    i4 = i3;
                                }
                            } else {
                                i5 = i9;
                            }
                            if (i4 == 0) {
                                while (arrayList2.size() > i13) {
                                    arrayList2.remove(arrayList2.size() - 1);
                                    arrayList3.remove(arrayList3.size() - 1);
                                    arrayList4.remove(arrayList4.size() - 1);
                                    arrayList5.remove(arrayList5.size() - 1);
                                }
                                arrayList2.add(Long.valueOf(wh9.a()));
                                if (i2 != 0) {
                                    z = i;
                                } else {
                                    z = i3;
                                }
                                arrayList3.add(Boolean.valueOf(z));
                                arrayList4.add(Integer.valueOf(i3));
                                arrayList5.add(0L);
                            }
                            ((Long) arrayList2.get(i13)).getClass();
                            if (i2 != 0) {
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && D3(mk0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(mk0Var.a));
                                }
                                arrayList7.add(new Object());
                            } else {
                                ((Boolean) arrayList3.get(i13)).getClass();
                                arrayList7.add(new Object());
                            }
                            i12++;
                            i7 = i3;
                            i9 = i5;
                        }
                    }
                    i6 = i7;
                    if (w3(mk0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) mk0Var.b).open;
                        wh9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (so9.n(mk0Var.b)) {
                        wh9.a();
                        arrayList7.add(new Object());
                    }
                }
                i8++;
                i7 = i6;
            } else {
                return;
            }
        }
    }

    public final ArrayList Y2() {
        return X2(0, this.t3.size(), 0, false);
    }

    public final boolean Y3(defpackage.mk0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.Y3(mk0, boolean):boolean");
    }

    public final boolean Y4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.Y4():boolean");
    }

    public final void Z1(y57 y57Var) {
        TLRPC.Document F0;
        String str;
        if (y57Var != null && (F0 = y57Var.F0()) != null) {
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            mk0 mk0Var = new mk0(pageblockaudio, 0, 0);
            t17 t17Var = new t17();
            mk0Var.g = t17Var;
            t17Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = y57Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                t17 t17Var2 = mk0Var.g;
                t17Var2.i = F0;
                t17Var2.e = str;
                t17Var2.a = (byte) 1;
                t17Var2.f = 0.0f;
            } else {
                t17Var.h = F0;
                t17Var.i = F0;
                t17Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            t3(mk0Var);
            if (z) {
                t17 t17Var3 = mk0Var.g;
                String str2 = t17Var3.e;
                IdentityHashMap identityHashMap = this.h4;
                am9 am9Var = (am9) identityHashMap.remove(t17Var3);
                if (am9Var != null) {
                    am9Var.b();
                }
                am9 am9Var2 = new am9(this.n3, str2, F0, new jk9(this, t17Var3, mk0Var));
                identityHashMap.put(t17Var3, am9Var2);
                am9Var2.d();
            }
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final boolean Z2() {
        mk0 mk0Var;
        ArrayList arrayList = this.t3;
        if (arrayList.isEmpty()) {
            mk0Var = null;
        } else {
            mk0Var = (mk0) b00.g(1, arrayList);
        }
        if (mk0Var != null && !D3(mk0Var.b) && !mk0Var.i && !w3(mk0Var) && !J2(mk0Var.b)) {
            if (!(F1(mk0Var) instanceof so9)) {
                return false;
            }
            d3(mk0Var);
            return true;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(mk0Var2);
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        post(new rj9(this, mk0Var2, (byte) 20));
        return true;
    }

    public final void Z3() {
        if (this.Q3) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.h();
        }
        this.p3.f();
        s4();
    }

    public final boolean Z4(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.Z4(android.view.View, float, float):boolean");
    }

    public final void a2(String str) {
        String str2;
        int i;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            TLRPC.TL_document tL_document = new TLRPC.TL_document();
            tL_document.id = 0L;
            tL_document.dc_id = 0;
            tL_document.size = file.length();
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            if (lastIndexOf >= 0 && (i = lastIndexOf + 1) < name.length()) {
                str2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(i).toLowerCase());
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "application/octet-stream";
            }
            tL_document.mime_type = str2;
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = name;
            tL_document.attributes.add(tL_documentAttributeFilename);
            b2(tL_document, str);
        }
    }

    public final void a3(mk0 mk0Var, boolean z) {
        int i;
        View F1 = F1(mk0Var);
        if (F1 instanceof xn9) {
            mi9 mi9Var = ((xn9) F1).r;
            mi9Var.O();
            if (z) {
                i = mi9Var.length();
            } else {
                i = 0;
            }
            mi9Var.setSelection(i);
            return;
        }
        b3(mk0Var, z);
    }

    public final void a4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A5;
        mi9 T4;
        int length5;
        int g5;
        int A6;
        boolean K3 = K3();
        lk9 lk9Var = this.v3;
        if (K3) {
            int i = lk9Var.p0;
            int i2 = lk9Var.q0;
            if (i2 == lk9Var.t0 && (T4 = T4(i, i2)) != null && (g5 = ck9.g(lk9Var.r0, lk9Var.u0, (length5 = T4.length()), 0)) < (A6 = uv6.A(lk9Var.r0, lk9Var.u0, length5, 0))) {
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                if (uo9.h(T4.getText(), g5, A6)) {
                    uo9.n(T4.getText(), g5, A6);
                    T4.f();
                    j4(i, i2);
                    kj9 kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                    s4();
                }
                T4.V1 = g5;
                T4.W1 = A6;
                T4.C();
            }
        } else if (x3()) {
            int i3 = lk9Var.p0;
            mi9 H2 = H2(i3);
            if (H2 != null && (g4 = ck9.g(lk9Var.r0, lk9Var.u0, (length4 = H2.length()), 0)) < (A5 = uv6.A(lk9Var.r0, lk9Var.u0, length4, 0))) {
                kj9 kj9Var3 = this.R3;
                if (kj9Var3 != null) {
                    kj9Var3.d();
                }
                if (uo9.h(H2.getText(), g4, A5)) {
                    uo9.n(H2.getText(), g4, A5);
                    H2.f();
                    h4(i3);
                    kj9 kj9Var4 = this.R3;
                    if (kj9Var4 != null) {
                        kj9Var4.h();
                    }
                    s4();
                }
                H2.V1 = g4;
                H2.W1 = A5;
                H2.C();
            }
        } else if (v3()) {
            int i4 = lk9Var.p0;
            mi9 r2 = r2(i4);
            if (r2 != null && (g3 = ck9.g(lk9Var.r0, lk9Var.u0, (length3 = r2.length()), 0)) < (A3 = uv6.A(lk9Var.r0, lk9Var.u0, length3, 0))) {
                kj9 kj9Var5 = this.R3;
                if (kj9Var5 != null) {
                    kj9Var5.d();
                }
                if (uo9.h(r2.getText(), g3, A3)) {
                    uo9.n(r2.getText(), g3, A3);
                    r2.f();
                    g4(i4);
                    kj9 kj9Var6 = this.R3;
                    if (kj9Var6 != null) {
                        kj9Var6.h();
                    }
                    s4();
                }
                r2.V1 = g3;
                r2.W1 = A3;
                r2.C();
            }
        } else if (F3()) {
            int i5 = lk9Var.p0;
            mi9 n4 = n4(i5);
            if (n4 != null && (g2 = ck9.g(lk9Var.r0, lk9Var.u0, (length2 = n4.length()), 0)) < (A2 = uv6.A(lk9Var.r0, lk9Var.u0, length2, 0))) {
                kj9 kj9Var7 = this.R3;
                if (kj9Var7 != null) {
                    kj9Var7.d();
                }
                if (uo9.h(n4.getText(), g2, A2)) {
                    uo9.n(n4.getText(), g2, A2);
                    n4.f();
                    i4(i5);
                    kj9 kj9Var8 = this.R3;
                    if (kj9Var8 != null) {
                        kj9Var8.h();
                    }
                    s4();
                }
                n4.V1 = g2;
                n4.W1 = A2;
                n4.C();
            }
        } else {
            so9 L4 = L4();
            if (L4 == null || (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = L4.getEditText().length()), 0)) >= (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                return;
            }
            kj9 kj9Var9 = this.R3;
            if (kj9Var9 != null) {
                kj9Var9.d();
            }
            if (uo9.h(L4.getEditText().getText(), g, A)) {
                uo9.n(L4.getEditText().getText(), g, A);
                L4.getEditText().f();
                L4.w();
                kj9 kj9Var10 = this.R3;
                if (kj9Var10 != null) {
                    kj9Var10.h();
                }
                s4();
            }
            mi9 editText = L4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            L4.getEditText().C();
        }
    }

    public final void a5(mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (mk0Var == null) {
            mk0Var = d5();
        }
        mk0 mk0Var2 = mk0Var;
        if (mk0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.t3;
            if (arrayList.indexOf(mk0Var2) >= 0 && !w3(mk0Var2) && !mk0Var2.i) {
                TL_iv.PageBlock pageBlock2 = mk0Var2.b;
                if (pageBlock != pageBlock2 && z3(pageBlock2) && z3(pageBlock)) {
                    so9 t2 = t2(arrayList.indexOf(mk0Var2));
                    if (t2 != null) {
                        z3 = t2.getEditText().getText();
                    } else {
                        z3 = so9.z(mk0Var2.b);
                    }
                    so9.b(pageBlock, z3);
                    TL_iv.RichText h = so9.h(mk0Var2.b);
                    if (h != null && so9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                X4(mk0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void b2(TLRPC.Document document, String str) {
        if (document != null) {
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            mk0 mk0Var = new mk0(pageblockdocument, 0, 0);
            t17 t17Var = new t17();
            mk0Var.g = t17Var;
            t17Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && dp1.t(str)) {
                    t17 t17Var2 = mk0Var.g;
                    t17Var2.h = document;
                    t17Var2.e = str;
                    t17Var2.a = (byte) 1;
                    t17Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                t17Var.h = document;
                t17Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            t3(mk0Var);
            if (z) {
                t17 t17Var3 = mk0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                am9 am9Var = (am9) identityHashMap.remove(t17Var3);
                if (am9Var != null) {
                    am9Var.b();
                }
                am9 am9Var2 = new am9(this.n3, str, document, new ik9(this, t17Var3, mk0Var, str));
                identityHashMap.put(t17Var3, am9Var2);
                am9Var2.d();
            }
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void b3(mk0 mk0Var, boolean z) {
        View F1 = F1(mk0Var);
        if (F1 instanceof fo9) {
            fo9 fo9Var = (fo9) F1;
            mi9 mi9Var = fo9Var.r;
            plb plbVar = fo9Var.G;
            if (plbVar != null) {
                if (!z) {
                    mi9Var.O();
                    mi9Var.setSelection(0);
                    return;
                } else if (!plbVar.g.isEmpty()) {
                    io9 m = fo9Var.w.m((TL_iv.pageTableCell) b00.g(1, fo9Var.G.g));
                    if (m != null) {
                        mi9 mi9Var2 = m.a;
                        mi9Var2.O();
                        mi9Var2.setSelection(mi9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (F1 instanceof so9)) {
            so9 so9Var = (so9) F1;
            if (so9Var.l()) {
                so9Var.f();
                return;
            }
        }
        mi9 R3 = R3(F1);
        if (R3 == null) {
            c3(mk0Var);
            return;
        }
        R3.O();
        if (z) {
            R3.setSelection(R3.length());
        }
    }

    public final void b4(int i) {
        int i2;
        kj9 kj9Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        SpannableStringBuilder spannableStringBuilder;
        int i6;
        int length;
        int g;
        int A;
        boolean z2;
        int i7;
        int length2;
        int g2;
        int A2;
        boolean z3;
        int i8;
        int length3;
        int g3;
        int A3;
        boolean z4;
        int i9;
        kj9 kj9Var2;
        int i10;
        int i11;
        int i12;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            boolean K3 = K3();
            vk9 vk9Var = this.p3;
            int i13 = 0;
            if (K3) {
                int i14 = lk9Var.p0;
                int i15 = lk9Var.q0;
                int i16 = lk9Var.t0;
                int i17 = lk9Var.r0;
                int i18 = lk9Var.u0;
                boolean J3 = J3(i, i14, i15, i17, i16, i18);
                if (!J3) {
                    i9 = v2(i);
                } else {
                    i9 = 0;
                }
                kj9 kj9Var3 = this.R3;
                if (kj9Var3 != null) {
                    kj9Var3.d();
                }
                this.Q3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    mi9 T4 = T4(i14, i19);
                    if (T4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = T4.length();
                        if (i19 == i15) {
                            i10 = i17;
                        } else {
                            i10 = 0;
                        }
                        if (i19 == i16) {
                            i11 = i18;
                        } else {
                            i11 = length4;
                        }
                        if (i15 == i16) {
                            i10 = Math.min(i17, i18);
                            i11 = Math.max(i17, i18);
                        }
                        int i20 = i10;
                        i12 = i15;
                        int max = Math.max(0, Math.min(i20, length4));
                        int max2 = Math.max(0, Math.min(i11, length4));
                        if (max < max2) {
                            if (!J3) {
                                if (i9 != 0) {
                                    T4.b(i9, max, max2);
                                }
                                T4.a(i, max, max2);
                            } else {
                                T4.b(i, max, max2);
                            }
                            T4.f();
                            T4.requestLayout();
                            j4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.Q3 = false;
                if (z5 && (kj9Var2 = this.R3) != null) {
                    kj9Var2.h();
                }
                vk9Var.f();
                if (z5) {
                    s4();
                }
            } else if (x3()) {
                int i21 = lk9Var.p0;
                mi9 H2 = H2(i21);
                if (H2 != null && (g3 = ck9.g(lk9Var.r0, lk9Var.u0, (length3 = H2.length()), 0)) < (A3 = uv6.A(lk9Var.r0, lk9Var.u0, length3, 0))) {
                    if ((H2.c(g3, A3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    kj9 kj9Var4 = this.R3;
                    if (kj9Var4 != null) {
                        kj9Var4.d();
                    }
                    this.Q3 = true;
                    if (z4) {
                        int v2 = v2(i);
                        if (v2 != 0) {
                            H2.b(v2, g3, A3);
                        }
                        H2.a(i, g3, A3);
                    } else {
                        H2.b(i, g3, A3);
                    }
                    this.Q3 = false;
                    h4(i21);
                    H2.f();
                    H2.requestLayout();
                    kj9 kj9Var5 = this.R3;
                    if (kj9Var5 != null) {
                        kj9Var5.h();
                    }
                    vk9Var.f();
                    s4();
                }
            } else if (v3()) {
                int i22 = lk9Var.p0;
                mi9 r2 = r2(i22);
                if (r2 != null && (g2 = ck9.g(lk9Var.r0, lk9Var.u0, (length2 = r2.length()), 0)) < (A2 = uv6.A(lk9Var.r0, lk9Var.u0, length2, 0))) {
                    if ((r2.c(g2, A2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = v2(i);
                    } else {
                        i8 = 0;
                    }
                    kj9 kj9Var6 = this.R3;
                    if (kj9Var6 != null) {
                        kj9Var6.d();
                    }
                    this.Q3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            r2.b(i8, g2, A2);
                        }
                        r2.a(i, g2, A2);
                    } else {
                        r2.b(i, g2, A2);
                    }
                    r2.f();
                    r2.requestLayout();
                    g4(i22);
                    this.Q3 = false;
                    kj9 kj9Var7 = this.R3;
                    if (kj9Var7 != null) {
                        kj9Var7.h();
                    }
                    vk9Var.f();
                    s4();
                }
            } else {
                boolean F3 = F3();
                int i23 = lk9Var.p0;
                if (F3) {
                    mi9 n4 = n4(i23);
                    if (n4 != null && (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = n4.length()), 0)) < (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                        if ((n4.c(g, A) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = v2(i);
                        } else {
                            i7 = 0;
                        }
                        kj9 kj9Var8 = this.R3;
                        if (kj9Var8 != null) {
                            kj9Var8.d();
                        }
                        this.Q3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                n4.b(i7, g, A);
                            }
                            n4.a(i, g, A);
                        } else {
                            n4.b(i, g, A);
                        }
                        n4.f();
                        n4.requestLayout();
                        i4(i23);
                        this.Q3 = false;
                        kj9 kj9Var9 = this.R3;
                        if (kj9Var9 != null) {
                            kj9Var9.h();
                        }
                        vk9Var.f();
                        s4();
                        return;
                    }
                    return;
                }
                int i24 = lk9Var.s0;
                int i25 = lk9Var.r0;
                int i26 = lk9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.x4.size()) {
                    int i27 = i;
                    boolean I3 = I3(i27, i23, i25, i24, i26);
                    boolean z6 = !I3;
                    if (!I3) {
                        i2 = v2(i27);
                    } else {
                        i2 = 0;
                    }
                    kj9 kj9Var10 = this.R3;
                    if (kj9Var10 != null) {
                        kj9Var10.d();
                    }
                    this.Q3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        mk0 D4 = D4(i28);
                        if (D4 != null) {
                            TL_iv.PageBlock pageBlock = D4.b;
                            if (z3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int g22 = g2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = g22;
                                }
                                int max3 = Math.max(i13, Math.min(i4, g22));
                                int max4 = Math.max(i13, Math.min(i5, g22));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    so9 t2 = t2(i28);
                                    if (t2 != null) {
                                        hn4 styleDelegate = t2.getStyleDelegate();
                                        if (!I3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        t2.getEditText().f();
                                        t2.getEditText().requestLayout();
                                        t2.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(so9.z(D4.b));
                                        if (!I3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            uo9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        uo9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        so9.b(D4.b, spannableStringBuilder);
                                    }
                                    z7 = true;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                }
                            }
                        }
                        i3 = i2;
                        z = z7;
                        z7 = z;
                        i28++;
                        i27 = i;
                        i2 = i3;
                        i13 = 0;
                    }
                    boolean z8 = z7;
                    this.Q3 = i13;
                    if (z8 && (kj9Var = this.R3) != null) {
                        kj9Var.h();
                    }
                    vk9Var.f();
                    if (z8) {
                        s4();
                    }
                }
            }
        }
    }

    public final void b5(mk0 mk0Var, TL_iv.PageBlock pageBlock) {
        if (mk0Var == null) {
            mk0Var = d5();
        }
        mk0 mk0Var2 = mk0Var;
        if (mk0Var2 == null) {
            return;
        }
        a5(mk0Var2, pageBlock, mk0Var2.c, mk0Var2.d, mk0Var2.e, mk0Var2.f);
    }

    public final void c2(Uri uri) {
        boolean contains;
        if (uri != null) {
            mk0 mk0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            String str2 = str;
            if (str2 != null) {
                contains = str2.startsWith("video");
            } else {
                contains = uri.toString().contains("video");
            }
            boolean z = contains;
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.c(new n35(this, uri, z, str2, i, mk0Var));
        }
    }

    public final void c3(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            ((so9) F1).A();
        } else if (F1 instanceof ai9) {
            ((ai9) F1).d.O();
        }
    }

    public final void c4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.c4(android.view.View):void");
    }

    public final void c5(mk0 mk0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (mk0Var == null) {
            mk0Var = d5();
        }
        mk0 mk0Var2 = mk0Var;
        if (mk0Var2 == null) {
            return;
        }
        if (i == 0) {
            a5(mk0Var2, mk0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, mk0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, mk0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = mk0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && mk0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        a5(mk0Var2, pageBlock, max, i2, z, z2);
    }

    public final void d2(rp6 rp6Var) {
        TL_iv.PageBlock pageblockvideo;
        xk9 xk9Var;
        String str = rp6Var.h;
        if (str == null) {
            str = rp6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        boolean c = wl9.c(rp6Var);
        if (!rp6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        mk0 mk0Var = new mk0(pageblockvideo, 0, 0);
        mk0Var.g = T3(rp6Var, str2);
        t3(mk0Var);
        t17 t17Var = mk0Var.g;
        if (c) {
            Q4(mk0Var, t17Var, rp6Var);
            xk9Var = this;
        } else {
            xk9Var = this;
            xk9Var.R4(mk0Var, t17Var, str2, rp6Var.b, rp6Var.F, rp6Var.G, rp6Var.E);
        }
        kj9 kj9Var2 = xk9Var.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        xk9Var.p3.onContentChanged();
    }

    public final void d3(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            so9 so9Var = (so9) F1;
            so9Var.A();
            mi9 editText = so9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (F1 instanceof ai9) {
            ai9 ai9Var = (ai9) F1;
            ai9Var.d.O();
            mi9 editText2 = ai9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void d4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A5;
        mi9 T4;
        int length5;
        int g5;
        int A6;
        boolean K3 = K3();
        vk9 vk9Var = this.p3;
        lk9 lk9Var = this.v3;
        if (K3) {
            int i = lk9Var.p0;
            int i2 = lk9Var.q0;
            if (i2 == lk9Var.t0 && (T4 = T4(i, i2)) != null && (g5 = ck9.g(lk9Var.r0, lk9Var.u0, (length5 = T4.length()), 0)) < (A6 = uv6.A(lk9Var.r0, lk9Var.u0, length5, 0))) {
                boolean h = uo9.h(T4.getText(), g5, A6);
                kj9 kj9Var = this.R3;
                if (h) {
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    uo9.n(T4.getText(), g5, A6);
                    T4.f();
                    j4(i, i2);
                    kj9 kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                    vk9Var.f();
                    s4();
                    return;
                }
                if (kj9Var != null) {
                    kj9Var.d();
                }
                if (uo9.g(T4.getText(), g5, A6)) {
                    uo9.m(T4.getText(), g5, A6);
                    T4.f();
                    j4(i, i2);
                    kj9 kj9Var3 = this.R3;
                    if (kj9Var3 != null) {
                        kj9Var3.h();
                    }
                    s4();
                }
                T4.V1 = g5;
                T4.W1 = A6;
                n3(false);
                J4(T4);
            }
        } else if (x3()) {
            int i3 = lk9Var.p0;
            mi9 H2 = H2(i3);
            if (H2 != null && (g4 = ck9.g(lk9Var.r0, lk9Var.u0, (length4 = H2.length()), 0)) < (A5 = uv6.A(lk9Var.r0, lk9Var.u0, length4, 0))) {
                boolean h2 = uo9.h(H2.getText(), g4, A5);
                kj9 kj9Var4 = this.R3;
                if (h2) {
                    if (kj9Var4 != null) {
                        kj9Var4.d();
                    }
                    uo9.n(H2.getText(), g4, A5);
                    H2.f();
                    h4(i3);
                    kj9 kj9Var5 = this.R3;
                    if (kj9Var5 != null) {
                        kj9Var5.h();
                    }
                    vk9Var.f();
                    s4();
                    return;
                }
                if (kj9Var4 != null) {
                    kj9Var4.d();
                }
                if (uo9.g(H2.getText(), g4, A5)) {
                    uo9.m(H2.getText(), g4, A5);
                    H2.f();
                    h4(i3);
                    kj9 kj9Var6 = this.R3;
                    if (kj9Var6 != null) {
                        kj9Var6.h();
                    }
                    s4();
                }
                H2.V1 = g4;
                H2.W1 = A5;
                n3(false);
                J4(H2);
            }
        } else if (v3()) {
            int i4 = lk9Var.p0;
            mi9 r2 = r2(i4);
            if (r2 != null && (g3 = ck9.g(lk9Var.r0, lk9Var.u0, (length3 = r2.length()), 0)) < (A3 = uv6.A(lk9Var.r0, lk9Var.u0, length3, 0))) {
                boolean h3 = uo9.h(r2.getText(), g3, A3);
                kj9 kj9Var7 = this.R3;
                if (h3) {
                    if (kj9Var7 != null) {
                        kj9Var7.d();
                    }
                    uo9.n(r2.getText(), g3, A3);
                    r2.f();
                    g4(i4);
                    kj9 kj9Var8 = this.R3;
                    if (kj9Var8 != null) {
                        kj9Var8.h();
                    }
                    vk9Var.f();
                    s4();
                    return;
                }
                if (kj9Var7 != null) {
                    kj9Var7.d();
                }
                if (uo9.g(r2.getText(), g3, A3)) {
                    uo9.m(r2.getText(), g3, A3);
                    r2.f();
                    g4(i4);
                    kj9 kj9Var9 = this.R3;
                    if (kj9Var9 != null) {
                        kj9Var9.h();
                    }
                    s4();
                }
                r2.V1 = g3;
                r2.W1 = A3;
                n3(false);
                J4(r2);
            }
        } else if (F3()) {
            int i5 = lk9Var.p0;
            mi9 n4 = n4(i5);
            if (n4 != null && (g2 = ck9.g(lk9Var.r0, lk9Var.u0, (length2 = n4.length()), 0)) < (A2 = uv6.A(lk9Var.r0, lk9Var.u0, length2, 0))) {
                boolean h4 = uo9.h(n4.getText(), g2, A2);
                kj9 kj9Var10 = this.R3;
                if (h4) {
                    if (kj9Var10 != null) {
                        kj9Var10.d();
                    }
                    uo9.n(n4.getText(), g2, A2);
                    n4.f();
                    i4(i5);
                    kj9 kj9Var11 = this.R3;
                    if (kj9Var11 != null) {
                        kj9Var11.h();
                    }
                    vk9Var.f();
                    s4();
                    return;
                }
                if (kj9Var10 != null) {
                    kj9Var10.d();
                }
                if (uo9.g(n4.getText(), g2, A2)) {
                    uo9.m(n4.getText(), g2, A2);
                    n4.f();
                    i4(i5);
                    kj9 kj9Var12 = this.R3;
                    if (kj9Var12 != null) {
                        kj9Var12.h();
                    }
                    s4();
                }
                n4.V1 = g2;
                n4.W1 = A2;
                n3(false);
                J4(n4);
            }
        } else {
            so9 L4 = L4();
            if (L4 == null || (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = L4.getEditText().length()), 0)) >= (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = uo9.h(L4.getEditText().getText(), g, A);
            kj9 kj9Var13 = this.R3;
            if (h5) {
                if (kj9Var13 != null) {
                    kj9Var13.d();
                }
                uo9.n(L4.getEditText().getText(), g, A);
                L4.getEditText().f();
                L4.w();
                kj9 kj9Var14 = this.R3;
                if (kj9Var14 != null) {
                    kj9Var14.h();
                }
                vk9Var.f();
                s4();
                return;
            }
            if (kj9Var13 != null) {
                kj9Var13.d();
            }
            if (uo9.g(L4.getEditText().getText(), g, A)) {
                uo9.m(L4.getEditText().getText(), g, A);
                L4.getEditText().f();
                L4.w();
                kj9 kj9Var15 = this.R3;
                if (kj9Var15 != null) {
                    kj9Var15.h();
                }
                s4();
            }
            mi9 editText = L4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            n3(false);
            J4(L4.getEditText());
        }
    }

    public final mk0 d5() {
        lk9 lk9Var;
        int i;
        mk0 P2 = P2();
        if (P2 == null && (lk9Var = this.v3) != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0) {
            return D4(i);
        }
        return P2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        mk0 mk0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        mk0 mk0Var2;
        mk0 mk0Var3;
        float f;
        mk0 mk0Var4;
        boolean z;
        mk0 mk0Var5;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.x4;
                if (i4 >= childCount) {
                    break;
                }
                int S = RecyclerView.S(getChildAt(i4));
                if (S >= 0 && S < arrayList.size()) {
                    mk0Var5 = (mk0) arrayList.get(S);
                } else {
                    mk0Var5 = null;
                }
                if (mk0Var5 != null) {
                    ArrayList arrayList3 = mk0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    id9 id9Var = new id9(this);
                    this.y4 = id9Var;
                    id9Var.a(null, null, null, this.o3, 1);
                    l0f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    mk0 mk0Var6 = null;
                    mk0 mk0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            if (S2 >= 0 && S2 < arrayList.size()) {
                                mk0Var = (mk0) arrayList.get(S2);
                            } else {
                                mk0Var = null;
                            }
                            if (mk0Var != null) {
                                ArrayList arrayList4 = mk0Var.k;
                                if (i6 < arrayList4.size()) {
                                    l = (Long) arrayList4.get(i6);
                                    i = childCount;
                                    view = childAt;
                                }
                            }
                            i = childCount;
                            view = childAt;
                            l = null;
                        } else {
                            i = childCount;
                            l = null;
                            mk0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int o4 = o4(i6, mk0Var6, true);
                            l2 = l;
                            int o42 = o4(i6, mk0Var7, false);
                            if (f4 - f2 <= gl.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = gl.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = gl.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = uv6.x(16.0f, getWidth(), M);
                                if (x - M2 > gl.M(8.0f)) {
                                    float floor = (float) Math.floor(kha.U0 / 3.0f);
                                    RectF rectF = gl.P;
                                    rectF.set(M2, o4 + f2, x, f4 - o42);
                                    mk0Var2 = mk0Var6;
                                    mk0Var3 = mk0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            mk0Var2 = mk0Var6;
                            mk0Var3 = mk0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            mk0Var2 = mk0Var6;
                            mk0Var3 = mk0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                mk0Var4 = mk0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                mk0Var4 = mk0Var2;
                                z = z2;
                            }
                            if (mk0Var != null && mk0Var == this.a4) {
                                z2 = z;
                                f3 = f;
                            } else {
                                float y = view.getY();
                                float height = view.getHeight() + y;
                                if (y < f2) {
                                    f2 = y;
                                }
                                if (height > f4) {
                                    f4 = height;
                                }
                                f3 = Math.min(f, view.getAlpha());
                                z2 = z;
                            }
                            mk0Var7 = mk0Var;
                        } else {
                            mk0Var7 = mk0Var3;
                            f3 = f;
                            mk0Var4 = mk0Var2;
                        }
                        i7++;
                        mk0Var6 = mk0Var4;
                        childCount = i;
                        i6 = i2;
                        i5 = i3;
                        arrayList = arrayList2;
                    }
                    i6++;
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e2(fo9 fo9Var) {
        fo9 fo9Var2 = this.q4;
        if (fo9Var2 != null && fo9Var2 != fo9Var) {
            LinkedHashSet linkedHashSet = fo9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                fo9Var2.w.invalidate();
                fo9Var2.v();
            }
        }
        this.q4 = fo9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        fo9Var.setCellSelectionListener(this.u4);
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            lk9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void e3(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            so9 so9Var = (so9) F1;
            so9Var.A();
            so9Var.getEditText().setSelection(0);
        } else if (F1 instanceof ai9) {
            ai9 ai9Var = (ai9) F1;
            ai9Var.d.O();
            ai9Var.getEditText().setSelection(0);
        }
    }

    public final void e4() {
        mi9 editText;
        Runnable nj9Var;
        int length;
        final int g;
        final int A;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            if (K3()) {
                int i = lk9Var.p0;
                int i2 = lk9Var.q0;
                if (i2 == lk9Var.t0) {
                    editText = T4(i, i2);
                    nj9Var = new uj9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (x3()) {
                int i3 = lk9Var.p0;
                editText = H2(i3);
                nj9Var = new mj9(this, i3, (byte) 0);
            } else if (v3()) {
                int i4 = lk9Var.p0;
                editText = r2(i4);
                nj9Var = new mj9(this, i4, (byte) 1);
            } else if (F3()) {
                int i5 = lk9Var.p0;
                editText = n4(i5);
                nj9Var = new mj9(this, i5, (byte) 2);
            } else {
                so9 L4 = L4();
                if (L4 != null) {
                    editText = L4.getEditText();
                    nj9Var = new nj9(L4, (byte) 0);
                } else {
                    return;
                }
            }
            final mi9 mi9Var = editText;
            final Runnable runnable = nj9Var;
            if (mi9Var != null && (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = mi9Var.length()), 0)) <= (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                Editable text = mi9Var.getText();
                int i6 = sm6.h;
                String str = null;
                if (text != null) {
                    sm6[] sm6VarArr = (sm6[]) text.getSpans(g, A, sm6.class);
                    if (sm6VarArr.length > 0) {
                        str = sm6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = mi9Var.getText().subSequence(g, A).toString();
                }
                final float M = gl.M(kha.S0 + 4);
                int i7 = pqb.G6;
                kqb kqbVar = this.o3;
                final int v0 = pqb.v0(i7, kqbVar);
                b82.W(getContext(), str, new gfc() {
                    @Override
                    public final void a(Object obj) {
                        sm6 a;
                        String str2 = (String) obj;
                        xk9 xk9Var = xk9.this;
                        xk9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = sm6.a(str2, v0, M)) == null) {
                            return;
                        }
                        kj9 kj9Var = xk9Var.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                        }
                        lk9 lk9Var2 = xk9Var.v3;
                        if (lk9Var2 != null) {
                            lk9Var2.e(false);
                        }
                        mi9 mi9Var2 = mi9Var;
                        mi9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = mi9Var2.getText();
                        int max = Math.max(0, Math.min(g, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                        runnable.run();
                        kj9 kj9Var2 = xk9Var.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                        }
                        xk9Var.p3.onContentChanged();
                        int min = Math.min(max + 1, mi9Var2.length());
                        mi9Var2.O();
                        xk9Var.post(new yj9(mi9Var2, min, (byte) 3));
                    }
                }, kqbVar);
            }
        }
    }

    public final void e5(float f, float f2) {
        TL_iv.pageTableCell o;
        fo9 fo9Var = this.q4;
        if (this.J3 && fo9Var != null && this.F3 == fo9Var && (o = fo9Var.o((int) ((f - fo9Var.getLeft()) - getLeft()), (int) ((f2 - fo9Var.getTop()) - getTop()))) != null && o != this.M3) {
            this.M3 = o;
            fo9Var.y(this.L3, o);
        }
    }

    public final ok9 f2() {
        int i;
        int i2;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w() && !F3()) {
            mk0 D4 = D4(lk9Var.p0);
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(D4);
            int indexOf2 = arrayList.indexOf(D4(lk9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    mk0 mk0Var = (mk0) arrayList.get(i3);
                    if (mk0Var.i || w3(mk0Var)) {
                        return null;
                    }
                }
                return new ok9(this, i, i2, lk9Var.r0, lk9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void f4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.f4():void");
    }

    public final void f5() {
        so9 so9Var;
        mk0 mk0Var;
        po9 po9Var;
        w99 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof so9) && (mk0Var = (so9Var = (so9) childAt).y) != null && (po9Var = so9Var.E) != null) {
                so9Var.d(mk0Var, po9Var, so9Var.F);
            }
        }
        post(new sj9(this, itemAnimator, (byte) 0));
    }

    public final int g2(int i) {
        mi9 H2 = H2(i);
        if (H2 != null) {
            return H2.length();
        }
        so9 t2 = t2(i);
        if (t2 != null) {
            return t2.getEditText().length();
        }
        mk0 D4 = D4(i);
        if (D4 == null) {
            return 0;
        }
        return so9.y(D4.b).length();
    }

    public final boolean g3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.g3(android.view.KeyEvent):boolean");
    }

    public final void g4(int i) {
        View F4 = F4(i);
        if (F4 instanceof th9) {
            ((th9) F4).b();
        }
    }

    public final void g5(mk0 mk0Var, String str) {
        mk0 mk0Var2;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    kj9 kj9Var = this.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    so9 t2 = t2(this.t3.indexOf(mk0Var));
                    if (t2 != null && (mk0Var2 = t2.y) != null) {
                        t2.J(mk0Var2.b, true);
                        t2.I = null;
                        t2.B();
                    }
                    kj9 kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                }
            }
        }
    }

    public mi9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof mi9) {
            return (mi9) findFocus;
        }
        return null;
    }

    public ml9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public qob getTextSelectionHelper() {
        return this.v3;
    }

    public final TL_iv.RichMessage h2() {
        if (j3()) {
            ArrayList<TL_iv.PageBlock> Y2 = Y2();
            if (Y2.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = Y2;
            richMessage.photos = A2();
            richMessage.documents = x2();
            return richMessage;
        }
        return null;
    }

    public final boolean h3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.h3(android.view.MotionEvent):boolean");
    }

    public final void h4(int i) {
        mk0 D4 = D4(i);
        mi9 H2 = H2(i);
        if (w3(D4) && H2 != null) {
            ((TL_iv.pageBlockDetails) D4.b).title = uo9.f(H2.getText());
        }
    }

    public final TL_iv.PageBlock i2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        mk0 mk0Var;
        TL_iv.RichText richText2;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            pageblockorderedlist = new TL_iv.pageBlockOrderedList();
            pageblocklist = null;
        } else {
            pageblocklist = new TL_iv.pageBlockList();
            pageblockorderedlist = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            xk9 xk9Var = this;
            ArrayList arrayList2 = xk9Var.t3;
            mk0 mk0Var2 = (mk0) arrayList2.get(i9);
            if (mk0Var2.k.size() > i8 || (i5 = mk0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (mk0Var2.d > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean D3 = D3(mk0Var2.b);
            if (!D3) {
                TL_iv.PageBlock pageBlock = mk0Var2.b;
                if (pageBlock == null) {
                    richText = null;
                } else {
                    richText = pageBlock.text;
                }
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            } else {
                richText = null;
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (D3) {
                I2(mk0Var2, arrayList3);
            }
            while (i11 < i7) {
                mk0 mk0Var3 = (mk0) arrayList2.get(i11);
                if (mk0Var3.k.size() > i8) {
                    break;
                }
                mk0Var = mk0Var2;
                int i12 = mk0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (D3(mk0Var3.b)) {
                            I2(mk0Var3, arrayList3);
                            i11++;
                            mk0Var2 = mk0Var;
                        }
                    } else {
                        if (mk0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        xk9 xk9Var2 = xk9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock i22 = xk9Var2.i2(i6, i12, i7, i8, z2, iArr2);
                        if (i22 != null) {
                            arrayList.add(i22);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        xk9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        mk0Var2 = mk0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            mk0Var = mk0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!D3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = dp1.n(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = mk0Var.e;
                    tL_pageListOrderedItemText.checked = mk0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = mk0Var.e;
                    tL_pageListItemText.checked = mk0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!D3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = dp1.n(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = mk0Var.e;
                        tL_pageListOrderedItemBlocks.checked = mk0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = mk0Var.e;
                        tL_pageListItemBlocks.checked = mk0Var.f;
                        pageblocklist.items.add(tL_pageListItemBlocks);
                    }
                } else {
                    i7 = i3;
                    i8 = i4;
                    i9 = i6;
                }
            }
            i10++;
            i7 = i3;
            i8 = i4;
            i9 = i6;
        }
        iArr[0] = i9;
        if (z) {
            if (!pageblockorderedlist.items.isEmpty()) {
                return pageblockorderedlist;
            }
        } else if (!pageblocklist.items.isEmpty()) {
            return pageblocklist;
        }
        return null;
    }

    public final boolean i3(defpackage.fo9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.i3(fo9, int, int):boolean");
    }

    public final void i4(int i) {
        View F4 = F4(i);
        if (F4 instanceof so9) {
            ((so9) F4).v();
        }
    }

    public final void i5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.i5(java.lang.CharSequence):void");
    }

    public final boolean j2() {
        mi9 editText;
        int length;
        int g;
        int A;
        Editable text;
        ll9[] ll9VarArr;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w() && lk9Var.p0 == lk9Var.s0) {
            if (K3()) {
                int i = lk9Var.p0;
                int i2 = lk9Var.q0;
                if (i2 == lk9Var.t0) {
                    editText = T4(i, i2);
                    if (editText != null && (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = editText.length()), 0)) < (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && g < A) {
                            for (ll9 ll9Var : (ll9[]) text.getSpans(g, A, ll9.class)) {
                                if (text.getSpanStart(ll9Var) >= A || text.getSpanEnd(ll9Var) <= g) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (x3()) {
                    editText = H2(lk9Var.p0);
                } else if (v3()) {
                    editText = r2(lk9Var.p0);
                } else if (F3()) {
                    editText = n4(lk9Var.p0);
                } else {
                    so9 L4 = L4();
                    if (L4 != null) {
                        editText = L4.getEditText();
                    }
                }
                if (editText != null) {
                    text = editText.getText();
                    return text == null ? true : true;
                }
            }
        }
        return false;
    }

    public final boolean j3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.j3():boolean");
    }

    public final void j4(int i, int i2) {
        io9 m;
        View F4 = F4(i);
        if (F4 instanceof fo9) {
            fo9 fo9Var = (fo9) F4;
            if (i2 == 0) {
                fo9Var.w();
                return;
            }
            TL_iv.pageTableCell g = fo9Var.g(i2);
            if (g != null && (m = fo9Var.getGrid().m(g)) != null) {
                plb.d(g, m.a.getText());
            }
        }
    }

    public final boolean k2() {
        int[] I4 = I4();
        if (I4 == null) {
            return l2(C2());
        }
        for (int i = I4[0]; i <= I4[1]; i++) {
            if (l2((mk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean l2(mk0 mk0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mk0Var != null && (indexOf = (arrayList = this.t3).indexOf(mk0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            mk0 mk0Var2 = (mk0) arrayList.get(indexOf);
            if (mk0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = mk0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !B3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !m2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((mk0) arrayList.get(indexOf - 1)).c < mk0Var2.c) {
                return false;
            }
            if (o3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean l3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (t17 t17Var : Q3((mk0) arrayList.get(i))) {
                if (t17Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void l4(mi9 mi9Var) {
        if (mi9Var == null) {
            return;
        }
        mi9Var.d2 = this.r3;
        mi9Var.setInlineButtonContext(this.n3);
        mi9Var.setInlineButtonClickListener(new wj9(this));
    }

    public final boolean m2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size() && D3(((mk0) arrayList.get(i)).b) && ((mk0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                so9Var.f.m();
                so9Var.h.m();
            } else if (childAt instanceof fo9) {
                fo9 fo9Var = (fo9) childAt;
                ho9 ho9Var = fo9Var.w;
                fo9Var.r.m();
                for (int i2 = 0; i2 < ho9Var.getChildCount(); i2++) {
                    View childAt2 = ho9Var.getChildAt(i2);
                    if (childAt2 instanceof io9) {
                        ((io9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof th9) {
                ((th9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof ai9) {
                ((ai9) childAt).getEditText().m();
            }
        }
    }

    public final int m4(int i) {
        Layout layout;
        View F4 = F4(i);
        if (!(F4 instanceof so9) || (layout = ((so9) F4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean n2() {
        int[] I4 = I4();
        if (I4 == null) {
            return o2(C2());
        }
        for (int i = I4[0]; i <= I4[1]; i++) {
            if (o2((mk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void n3(boolean z) {
        lk9 lk9Var = this.v3;
        if (lk9Var != null) {
            if (z) {
                lk9Var.e(false);
            } else {
                gl.r(lk9Var.m0);
                lk9Var.t();
            }
        }
        if (z) {
            U2();
        } else {
            m3();
        }
    }

    public final mi9 n4(int i) {
        View F4 = F4(i);
        if (F4 instanceof so9) {
            return ((so9) F4).getAuthorEditText();
        }
        return null;
    }

    public final boolean o2(mk0 mk0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mk0Var == null || (indexOf = (arrayList = this.t3).indexOf(mk0Var)) < 0 || mk0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((mk0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean o3(int i) {
        if (((mk0) this.t3.get(i)).c + 1 <= ce7.s1(this.n3).l4.i0.f() - 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        View G;
        int i5 = i4 - i2;
        int i6 = this.S3;
        if (i6 > 0 && i5 < i6) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            if (findFocus == null) {
                G = null;
            } else {
                G = G(findFocus);
            }
            if (G != null) {
                int M = (gl.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new mj9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2() {
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            if (kj9Var.e || !kj9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p3(int i, boolean z, boolean z2) {
        boolean z3;
        mk0 mk0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                mk0 mk0Var2 = (mk0) arrayList.get(i);
                if (z) {
                    if (mk0Var2.c > 0) {
                        s2(i);
                        return true;
                    }
                } else if (mk0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = mk0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !B3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || m2(i)) && o3(i)) {
                        if (i > 0) {
                            mk0Var = (mk0) arrayList.get(i - 1);
                        } else {
                            mk0Var = null;
                        }
                        if (z3) {
                            mk0Var2.c = 1;
                            if (mk0Var != null && mk0Var.d > 0) {
                                i3 = 1;
                            }
                            mk0Var2.d = i3;
                            return true;
                        }
                        mk0Var2.c = mk0Var.c;
                        if (mk0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        mk0Var2.d = i2;
                        mk0Var2.e = false;
                        mk0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((mk0) arrayList.get(i - 1)).c >= mk0Var2.c)) && o3(i)) {
                    mk0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void q2(mk0 mk0Var, t17 t17Var) {
        vk9 vk9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (t17Var == null) {
            for (t17 t17Var2 : Q3(mk0Var)) {
                am9 am9Var = (am9) identityHashMap2.remove(t17Var2);
                if (am9Var != null) {
                    am9Var.b();
                }
                wl9 wl9Var = (wl9) identityHashMap.remove(t17Var2);
                if (wl9Var != null) {
                    wl9Var.a();
                }
            }
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(mk0Var);
            if (indexOf >= 0) {
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                arrayList.remove(indexOf);
                this.g3.O(true);
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
            }
            vk9Var.onContentChanged();
            return;
        }
        am9 am9Var2 = (am9) identityHashMap2.remove(t17Var);
        if (am9Var2 != null) {
            am9Var2.b();
        }
        wl9 wl9Var2 = (wl9) identityHashMap.remove(t17Var);
        if (wl9Var2 != null) {
            wl9Var2.a();
        }
        kj9 kj9Var3 = this.R3;
        if (kj9Var3 != null) {
            kj9Var3.d();
        }
        u4(mk0Var, t17Var);
        kj9 kj9Var4 = this.R3;
        if (kj9Var4 != null) {
            kj9Var4.h();
        }
        vk9Var.onContentChanged();
    }

    public final void q3(boolean z) {
        mk0 C2;
        int[] I4 = I4();
        if (I4 != null) {
            int i = I4[0];
            int i2 = I4[1];
            if (i == i2) {
                C2 = (mk0) this.t3.get(i);
            } else {
                q4(i, i2, z);
                return;
            }
        } else {
            C2 = C2();
        }
        if (C2 != null) {
            Y3(C2, z);
        }
    }

    public final boolean q4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (p3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    mk0 mk0Var = (mk0) arrayList.get(i);
                    if (mk0Var.c >= 1 && (i == 0 || ((mk0) arrayList.get(i - 1)).c < mk0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (p3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    w4();
                    if (findFocus() instanceof mi9) {
                        W1();
                    } else {
                        this.g3.O(false);
                    }
                    kj9 kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final mi9 r2(int i) {
        View F4 = F4(i);
        if (F4 instanceof th9) {
            return ((th9) F4).getCaptionEditText();
        }
        return null;
    }

    public final void r3(mk0 mk0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = mk0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.u3.containsKey(l))) {
                mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                mk0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    mk0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = wn9.b;
                tac K = tac.K(wn9.class);
                K.H = mk0Var2;
                K.I = this.n4;
                arrayList2.add(K);
                this.x4.add(mk0Var2);
            }
        }
    }

    public final void r4(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof ul9) {
            ul9 ul9Var = (ul9) F1;
            ArrayList arrayList = ul9Var.E;
            if (ul9Var.a != null) {
                ul9Var.p();
                if (ul9Var.a0 >= arrayList.size()) {
                    ul9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                ul9Var.q(false);
                ul9Var.requestLayout();
                ul9Var.invalidate();
            }
        }
    }

    public final void s2(int i) {
        mk0 mk0Var;
        int i2;
        ArrayList arrayList = this.t3;
        mk0 mk0Var2 = (mk0) arrayList.get(i);
        int i3 = mk0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            mk0Var2.c = i4;
            if (i4 == 0) {
                mk0Var2.d = 0;
                mk0Var2.e = false;
                mk0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (mk0Var = (mk0) arrayList.get(i)).c) > i3) {
                    mk0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void s3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.s3():void");
    }

    public final void s4() {
        post(new s72(this, (byte) 3));
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(y57 y57Var) {
        this.q3 = y57Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        V2(arrayList, cm9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((mk0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final so9 t2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (!(m instanceof so9)) {
            return null;
        }
        return (so9) m;
    }

    public final void t3(defpackage.mk0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.t3(mk0):void");
    }

    public final void t4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            mk0 mk0Var = (mk0) arrayList.get(max);
            if (mk0Var.c > 0) {
                View F1 = F1(mk0Var);
                if (F1 instanceof so9) {
                    ((so9) F1).F();
                }
            }
        }
    }

    public final void u2() {
        F2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new kj9(this.w4);
        E4();
        this.R3.j();
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.R();
        }
    }

    public final void u4(mk0 mk0Var, t17 t17Var) {
        int i;
        if (mk0Var == null) {
            return;
        }
        if (A3(mk0Var.b)) {
            ArrayList f3 = f3(mk0Var.b);
            ArrayList arrayList = mk0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(t17Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                mk0Var.h.remove(i);
                if (f3 != null && i < f3.size()) {
                    f3.remove(i);
                }
            }
            if (mk0Var.h.isEmpty()) {
                v4(mk0Var);
                return;
            }
            int size = mk0Var.h.size();
            ccc cccVar = this.g3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = mk0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) f3.get(0);
                mk0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                mk0Var.g = (t17) mk0Var.h.get(0);
                mk0Var.h = null;
                cccVar.O(true);
                r4(mk0Var);
                return;
            }
            cccVar.O(true);
            r4(mk0Var);
            return;
        }
        v4(mk0Var);
    }

    public final boolean v3() {
        int i;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0 && i >= 0 && i < this.x4.size()) {
            return F4(i) instanceof th9;
        }
        return false;
    }

    public final void v4(mk0 mk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean w2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            boolean z = mk0Var.i;
            ArrayList arrayList2 = mk0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new zz0((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mk0 mk0Var2 = (mk0) arrayList.get(i3);
            ArrayList arrayList3 = mk0Var2.k;
            if (arrayList3.size() == 1 && (mk0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = mk0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    mk0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void w4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                mk0 mk0Var = (mk0) arrayList.get(i);
                if (mk0Var.c > 0 && mk0Var.d > 0 && !D3(mk0Var.b)) {
                    int i2 = mk0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        mk0 mk0Var2 = (mk0) arrayList.get(i4);
                        int i5 = mk0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !D3(mk0Var2.b)) {
                            if (mk0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    mk0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList x2() {
        TLRPC.Document document;
        t17 t17Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                mk0 mk0Var = (mk0) arrayList2.get(i);
                if ((mk0Var.b instanceof TL_iv.pageBlockDocument) && (t17Var = mk0Var.g) != null && t17Var.b() && (document2 = mk0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) mk0Var.b).document_id = document2.id;
                }
                for (t17 t17Var2 : Q3(mk0Var)) {
                    if (t17Var2.b() && (document = t17Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(t17Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean x3() {
        int i;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0 && w3(D4(i))) {
            return true;
        }
        return false;
    }

    public final void x4(String str) {
        lk9 lk9Var = this.v3;
        V1(lk9Var.p0, lk9Var.r0, lk9Var.s0, lk9Var.u0, str.split("\n", -1));
    }

    public final ArrayList y2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t17 t17Var : Q3((mk0) arrayList2.get(i))) {
                if (t17Var.b() && (document = t17Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(t17Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final t17 y4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document R2 = R2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (R2 != null) {
                t17 t17Var = new t17();
                t17Var.c = true;
                t17Var.a = (byte) 2;
                t17Var.h = R2;
                t17Var.i = R2;
                return t17Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document R22 = R2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (R22 != null) {
                t17 t17Var2 = new t17();
                t17Var2.d = true;
                t17Var2.a = (byte) 2;
                t17Var2.h = R22;
                return t17Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document R23 = R2(pageblockvideo.video_id);
                if (R23 != null) {
                    t17 t17Var3 = new t17();
                    t17Var3.b = true;
                    t17Var3.a = (byte) 2;
                    t17Var3.h = R23;
                    t17Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < R23.attributes.size(); i++) {
                        if (R23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) R23.attributes.get(i);
                            t17Var3.j = tL_documentAttributeVideo.w;
                            t17Var3.k = tL_documentAttributeVideo.h;
                            return t17Var3;
                        }
                    }
                    return t17Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i2 == 0) {
                    photo = null;
                } else {
                    int i3 = 0;
                    loop1: while (true) {
                        if (i3 < this.t3.size()) {
                            for (t17 t17Var4 : Q3((mk0) this.t3.get(i3))) {
                                if (t17Var4 != null && (photo = t17Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            TL_iv.RichMessage richMessage = this.s3;
                            if (richMessage != null && (arrayList = richMessage.photos) != null) {
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    TLRPC.Photo photo2 = arrayList.get(i4);
                                    i4++;
                                    photo = photo2;
                                    if (photo != null && photo.id == j) {
                                        break;
                                    }
                                }
                            }
                            HashMap hashMap = vl9.a;
                            synchronized (vl9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) vl9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    t17 t17Var5 = new t17();
                    t17Var5.a = (byte) 2;
                    t17Var5.g = photo;
                    t17Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.Z0(false), false, null, false);
                    if (x != null) {
                        t17Var5.j = x.w;
                        t17Var5.k = x.h;
                    }
                    return t17Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList z2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t17 t17Var : Q3((mk0) arrayList2.get(i))) {
                if (t17Var.b() && (photo = t17Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(t17Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void z4(mk0 mk0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 != null && mk0Var != null && (pageBlock = mk0Var.b) != null) {
            boolean A3 = A3(pageBlock);
            TL_iv.PageBlock pageBlock2 = mk0Var.b;
            if (A3) {
                ArrayList f3 = f3(pageBlock2);
                mk0Var.h = new ArrayList();
                if (f3 != null) {
                    for (int i = 0; i < f3.size(); i++) {
                        t17 y4 = y4((TL_iv.PageBlock) f3.get(i));
                        ArrayList arrayList = mk0Var.h;
                        if (y4 == null) {
                            y4 = new t17();
                        }
                        arrayList.add(y4);
                    }
                    return;
                }
                return;
            }
            t17 y42 = y4(pageBlock2);
            if (y42 != null) {
                mk0Var.g = y42;
            }
        }
    }
}
