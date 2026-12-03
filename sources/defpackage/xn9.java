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
public final class xn9 extends pfc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public b92 G3;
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
    public km9 R3;
    public int S3;
    public ml9 T3;
    public final d92 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public jl0 a4;
    public boolean b4;
    public final pn9 c4;
    public final vm9 d4;
    public final qn9 e4;
    public final rn9 f4;
    public final sn9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public jl0 j4;
    public jl0 k4;
    public final tn9 l4;
    public final dn9 m4;
    public final int n3;
    public final en9 n4;
    public final rtb o3;
    public final fn9 o4;
    public final vn9 p3;
    public final gn9 p4;
    public s87 q3;
    public gr9 q4;
    public boolean r3;
    public by5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final wm9 u4;
    public final ln9 v3;
    public final hn9 v4;
    public final jsb w3;
    public final u59 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public jg9 y4;
    public int z3;
    public int z4;

    public xn9(Context context, int i, rtb rtbVar, vn9 vn9Var) {
        super(context, i, 0, false, new qn8(r2, (byte) 13), new ik9(r2, (byte) 3), null, rtbVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new d92(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new pn9(this);
        this.d4 = new vm9(this);
        this.e4 = new qn9(this);
        this.f4 = new rn9(this);
        this.g4 = new sn9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new tn9(this);
        this.m4 = new dn9(this);
        this.n4 = new en9(this);
        this.o4 = new fn9(this);
        this.p4 = new gn9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new wm9(this);
        this.v4 = new hn9(this);
        u59 u59Var = new u59(this, (byte) 4);
        this.w4 = u59Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        xn9[] xn9VarArr = {this};
        this.n3 = i;
        this.o3 = rtbVar;
        this.p3 = vn9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        L1(new qn8(this, (byte) 14), false);
        setReorderLongPressEnabled(false);
        G1(true);
        ln9 ln9Var = new ln9(this, vn9Var);
        this.v3 = ln9Var;
        ln9Var.Q(this);
        ln9Var.z0 = this.f3;
        jsb m = ln9Var.m(context);
        this.w3 = m;
        ol.C2(m);
        ln9Var.D = new nn9(this, vn9Var);
        j(new ck1(this, vn9Var, (byte) 11));
        this.R3 = new km9(u59Var);
    }

    public static boolean A3(jl0 jl0Var) {
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !tr9.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        if (!H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !E3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean I3(jl0 jl0Var) {
        if (jl0Var != null && !jl0Var.i && !A3(jl0Var) && (jl0Var.b instanceof TL_iv.pageBlockParagraph) && jl0Var.c == 0 && jl0Var.d == 0 && !jl0Var.e && jl0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void M2(jl0 jl0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            m47 m47Var = jl0Var.g;
            if (m47Var != null && m47Var.b()) {
                TL_iv.PageBlock pageBlock2 = jl0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        jl0Var.b.caption.text = new TL_iv.textEmpty();
                        jl0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(jl0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            m47 m47Var2 = jl0Var.g;
            if (m47Var2 != null && m47Var2.b()) {
                TL_iv.PageBlock pageBlock3 = jl0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        jl0Var.b.caption.text = new TL_iv.textEmpty();
                        jl0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(jl0Var.b);
                }
            }
        } else {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock4 = jl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock4);
                List U3 = U3(jl0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; j3 != null && i3 < j3.size() && i3 < U3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) j3.get(i3);
                    if (((m47) U3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            sk9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (jl0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = jl0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = jl0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    sk9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                m47 m47Var3 = jl0Var.g;
                if (m47Var3 != null && m47Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = jl0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            jl0Var.b.caption.text = new TL_iv.textEmpty();
                            jl0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(jl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                m47 m47Var4 = jl0Var.g;
                if (m47Var4 != null && (document = m47Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (m47Var4 != null && m47Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = jl0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        sk9.d(pageBlock7);
                        arrayList.add(jl0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = oo9.N;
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
                    arrayList.add(jl0Var.b);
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
                                    wob.c(pagetablecell, "");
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
                if (Y4(pageblocktable)) {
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

    public static boolean N2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void O2(TL_iv.PageBlock pageBlock) {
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

    public static void Q2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            V1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            jl0 jl0Var = new jl0(pageBlock, i, i2);
                            jl0Var.e = z2;
                            jl0Var.f = z3;
                            arrayList.add(jl0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new jl0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        V1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    R2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            V1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock Q3(jl0 jl0Var, m47 m47Var) {
        int i;
        boolean E3 = E3(jl0Var.b);
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (E3) {
            ArrayList j3 = j3(pageBlock);
            ArrayList arrayList = jl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(m47Var);
            } else {
                i = -1;
            }
            if (i >= 0 && j3 != null && i < j3.size()) {
                return (TL_iv.PageBlock) j3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void R2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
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
                    V1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    Q2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
                V1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                Q2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void R3(defpackage.xn9[] r20, java.util.ArrayList r21, defpackage.kfc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.R3(xn9[], java.util.ArrayList, kfc):void");
    }

    public static List U3(jl0 jl0Var) {
        if (jl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (E3(jl0Var.b)) {
            ArrayList arrayList = jl0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        m47 m47Var = jl0Var.g;
        if (m47Var != null) {
            return Collections.singletonList(m47Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void V1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        jl0 jl0Var = new jl0(pageblockparagraph, i, i2);
        jl0Var.e = z;
        jl0Var.f = z2;
        arrayList.add(jl0Var);
    }

    public static ml9 V3(View view) {
        if (view instanceof tr9) {
            return ((tr9) view).getEditText();
        }
        if (view instanceof tk9) {
            return ((tk9) view).getCaptionEditText();
        }
        if (view instanceof al9) {
            return ((al9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock W3(TL_iv.PageBlock pageBlock) {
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

    public static gr9 X2(ml9 ml9Var) {
        for (ViewParent parent = ml9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof gr9) {
                return (gr9) parent;
            }
        }
        return null;
    }

    public static m47 X3(ks6 ks6Var, String str) {
        boolean z;
        int i;
        m47 m47Var = new m47();
        m47Var.b = ks6Var.b;
        m47Var.e = str;
        m47Var.j = ks6Var.F;
        m47Var.k = ks6Var.G;
        String str2 = ks6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = ks6Var.J;
        }
        m47Var.l = i;
        if (!z) {
            i2 = ks6Var.K;
        }
        m47Var.m = i2;
        m47Var.a = (byte) 1;
        m47Var.f = 0.0f;
        return m47Var;
    }

    public static boolean Y4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(vr9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!wob.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void Z2(ArrayList arrayList, ArrayList arrayList2, Map map) {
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
                        arrayList.add(new jl0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        Z2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new jl0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        jl0 jl0Var = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        jl0Var.i = true;
                        arrayList.add(jl0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = wk9.a();
                        Z2(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((jl0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new jl0(pageBlock, 0, 0));
                    }
                } else {
                    R2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout Z4(gr9 gr9Var, boolean z) {
        int i;
        jr9 m;
        wob model = gr9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : gr9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (wob.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = gr9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return gr9Var;
    }

    public static ArrayList a3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        Z2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList j3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] l5(gr9 gr9Var) {
        int i;
        int i2;
        wob wobVar = gr9Var.G;
        if (wobVar != null) {
            i = wobVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            ml9 n = gr9Var.n(i);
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

    public static boolean o3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !G3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean o4(ml9 ml9Var, float f, float f2) {
        int[] iArr;
        if (ml9Var != null && ml9Var.getVisibility() == 0) {
            ml9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= ml9Var.getWidth() && f4 <= ml9Var.getHeight()) {
                int offsetForPosition = ml9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                ml9Var.Q();
                ml9Var.setSelection(Math.max(0, Math.min(offsetForPosition, ml9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int s4(int i, jl0 jl0Var, boolean z) {
        int i2;
        if (jl0Var == null) {
            return ol.M(2.0f);
        }
        if (z) {
            i2 = jl0Var.l;
        } else {
            i2 = jl0Var.m;
        }
        int size = jl0Var.k.size() - i2;
        return cn9.y(16.0f, Math.max(0, i - size), ol.M(2.0f));
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tr9) {
                ((tr9) childAt).setLocked(z);
            } else if (childAt instanceof gr9) {
                ((gr9) childAt).setLocked(z);
            } else if (childAt instanceof tk9) {
                ((tk9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof al9) {
                ((al9) childAt).setLocked(z);
            } else if (childAt instanceof el9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(jl0 jl0Var, jl0 jl0Var2) {
        ArrayList arrayList = jl0Var.k;
        int i = 0;
        if (jl0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = jl0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public static boolean y3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public static int z2(int i) {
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

    public final boolean A2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            jl0 jl0Var = (jl0) arrayList.get(i);
            boolean z = jl0Var.i;
            ArrayList arrayList2 = jl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new w01((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jl0 jl0Var2 = (jl0) arrayList.get(i3);
            ArrayList arrayList3 = jl0Var2.k;
            if (arrayList3.size() == 1 && (jl0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = jl0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    jl0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void A4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                jl0 jl0Var = (jl0) arrayList.get(i);
                if (jl0Var.c > 0 && jl0Var.d > 0 && !H3(jl0Var.b)) {
                    int i2 = jl0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        jl0 jl0Var2 = (jl0) arrayList.get(i4);
                        int i5 = jl0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !H3(jl0Var2.b)) {
                            if (jl0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    jl0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList B2() {
        TLRPC.Document document;
        m47 m47Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                jl0 jl0Var = (jl0) arrayList2.get(i);
                if ((jl0Var.b instanceof TL_iv.pageBlockDocument) && (m47Var = jl0Var.g) != null && m47Var.b() && (document2 = jl0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) jl0Var.b).document_id = document2.id;
                }
                for (m47 m47Var2 : U3(jl0Var)) {
                    if (m47Var2.b() && (document = m47Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(m47Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean B3() {
        int i;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w() && (i = ln9Var.p0) == ln9Var.s0 && A3(H4(i))) {
            return true;
        }
        return false;
    }

    public final void B4(String str) {
        ln9 ln9Var = this.v3;
        Z1(ln9Var.p0, ln9Var.r0, ln9Var.s0, ln9Var.u0, str.split("\n", -1));
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (m47 m47Var : U3((jl0) arrayList2.get(i))) {
                if (m47Var.b() && (document = m47Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(m47Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final m47 C4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document V2 = V2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (V2 != null) {
                m47 m47Var = new m47();
                m47Var.c = true;
                m47Var.a = (byte) 2;
                m47Var.h = V2;
                m47Var.i = V2;
                return m47Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document V22 = V2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (V22 != null) {
                m47 m47Var2 = new m47();
                m47Var2.d = true;
                m47Var2.a = (byte) 2;
                m47Var2.h = V22;
                return m47Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document V23 = V2(pageblockvideo.video_id);
                if (V23 != null) {
                    m47 m47Var3 = new m47();
                    m47Var3.b = true;
                    m47Var3.a = (byte) 2;
                    m47Var3.h = V23;
                    m47Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < V23.attributes.size(); i++) {
                        if (V23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) V23.attributes.get(i);
                            m47Var3.j = tL_documentAttributeVideo.w;
                            m47Var3.k = tL_documentAttributeVideo.h;
                            return m47Var3;
                        }
                    }
                    return m47Var3;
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
                            for (m47 m47Var4 : U3((jl0) this.t3.get(i3))) {
                                if (m47Var4 != null && (photo = m47Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = vo9.a;
                            synchronized (vo9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) vo9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    m47 m47Var5 = new m47();
                    m47Var5.a = (byte) 2;
                    m47Var5.g = photo;
                    m47Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.Z0(false), false, null, false);
                    if (x != null) {
                        m47Var5.j = x.w;
                        m47Var5.k = x.h;
                    }
                    return m47Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (m47 m47Var : U3((jl0) arrayList2.get(i))) {
                if (m47Var.b() && (photo = m47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(m47Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void D4(jl0 jl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 != null && jl0Var != null && (pageBlock = jl0Var.b) != null) {
            boolean E3 = E3(pageBlock);
            TL_iv.PageBlock pageBlock2 = jl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock2);
                jl0Var.h = new ArrayList();
                if (j3 != null) {
                    for (int i = 0; i < j3.size(); i++) {
                        m47 C4 = C4((TL_iv.PageBlock) j3.get(i));
                        ArrayList arrayList = jl0Var.h;
                        if (C4 == null) {
                            C4 = new m47();
                        }
                        arrayList.add(C4);
                    }
                    return;
                }
                return;
            }
            m47 C42 = C4(pageBlock2);
            if (C42 != null) {
                jl0Var.g = C42;
            }
        }
    }

    public final ArrayList E2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                for (m47 m47Var : U3((jl0) arrayList2.get(i))) {
                    if (m47Var.b() && (photo = m47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(m47Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList E4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jl0 jl0Var = (jl0) obj;
            boolean E3 = E3(jl0Var.b);
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (j3 != null) {
                    int size2 = j3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = j3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        m47 C4 = C4(pageBlock2);
                        if (C4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(C4);
                        }
                    }
                    j3.clear();
                    j3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    jl0Var.h = arrayList4;
                    arrayList2.add(jl0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(jl0Var);
            } else {
                m47 C42 = C4(pageBlock);
                if (C42 != null) {
                    jl0Var.g = C42;
                    arrayList2.add(jl0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void F2() {
        km9 km9Var = this.R3;
        if (km9Var != null) {
            km9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = dp9.g(arrayList);
        J2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        Z2(arrayList, dp9.b(g), hashMap);
        this.g3.O(false);
        km9 km9Var2 = this.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        vn9 vn9Var = this.p3;
        if (vn9Var != null) {
            vn9Var.onContentChanged();
            vn9Var.L();
        }
    }

    public final void F4(int i, int i2, int i3) {
        ml9 editText;
        if (i >= 0) {
            View m = this.f3.m(i);
            if (m instanceof tr9) {
                tr9 tr9Var = (tr9) m;
                if (i2 == 1 && tr9Var.l()) {
                    editText = tr9Var.getAuthorEditText();
                } else {
                    editText = tr9Var.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof gr9) {
                gr9 gr9Var = (gr9) m;
                ml9 n = gr9Var.n(i2);
                if (n == null) {
                    n = gr9Var.n(0);
                }
                if (n != null) {
                    n.Q();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof tk9) {
                ml9 captionEditText = ((tk9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final jl0 G2() {
        int i;
        jl0 H4;
        jl0 T2 = T2();
        if (T2 != null) {
            return T2;
        }
        ln9 ln9Var = this.v3;
        if (ln9Var != null && (i = ln9Var.p0) >= 0 && (H4 = H4(i)) != null) {
            return H4;
        }
        return null;
    }

    public final void G4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jk9) {
                jk9 jk9Var = (jk9) childAt;
                jk9Var.b.a(jk9Var.a, new ik9(jk9Var, (byte) 0));
            }
        }
        invalidate();
    }

    public final void H2() {
        ArrayList arrayList;
        ln9 ln9Var = this.v3;
        int i = ln9Var.p0;
        int i2 = ln9Var.r0;
        int i3 = ln9Var.s0;
        if (!Z1(i, i2, i3, ln9Var.u0, new String[]{""})) {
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
                jl0 jl0Var = (jl0) arrayList3.get(max);
                if (jl0Var.t == 0 && arrayList.indexOf(jl0Var) >= 0) {
                    arrayList2.add(jl0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                km9 km9Var = this.R3;
                if (km9Var != null) {
                    km9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new jl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.u3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((jl0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                A2();
                Z3();
                A4();
                ln9Var.e(false);
                this.g3.O(false);
                km9 km9Var2 = this.R3;
                if (km9Var2 != null) {
                    km9Var2.h();
                }
                post(new rm9(this, (jl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final jl0 H4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                return (jl0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean I2() {
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            ln9Var.e(false);
            return true;
        } else if (this.q4 == null) {
            return false;
        } else {
            P2();
            return true;
        }
    }

    public final void I4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new jl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new jl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void J2() {
        ln9 ln9Var = this.v3;
        if (ln9Var != null) {
            ln9Var.e(true);
        }
        P2();
        q3();
        IdentityHashMap identityHashMap = this.h4;
        for (bp9 bp9Var : identityHashMap.values()) {
            bp9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        for (wo9 wo9Var : identityHashMap2.values()) {
            wo9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean J3() {
        int i;
        jl0 H4;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w() && (i = ln9Var.p0) == ln9Var.s0 && i >= 0 && i < this.x4.size() && ln9Var.q0 == 1 && ln9Var.t0 == 1 && (H4 = H4(i)) != null && tr9.n(H4.b)) {
            return true;
        }
        return false;
    }

    public final View J4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override
    public final boolean K1() {
        return this.b4;
    }

    public final int K2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (A3((jl0) arrayList.get(i3))) {
                i2++;
            } else if (((jl0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean K3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    jl0 jl0Var = (jl0) arrayList.get(i);
                    if (!jl0Var.i && !A3(jl0Var)) {
                        if (!jl0Var.k.isEmpty() || tr9.n(jl0Var.b)) {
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

    public final int[] K4() {
        int i;
        ArrayList arrayList = this.t3;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            int indexOf = arrayList.indexOf(H4(ln9Var.p0));
            int indexOf2 = arrayList.indexOf(H4(ln9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        jl0 T2 = T2();
        if (T2 != null) {
            i = arrayList.indexOf(T2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final ml9 L2(int i) {
        if (!A3(H4(i))) {
            return null;
        }
        View J4 = J4(i);
        if (!(J4 instanceof al9)) {
            return null;
        }
        return ((al9) J4).getEditText();
    }

    public final boolean L3() {
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            int i = ln9Var.p0;
            int i2 = ln9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    jl0 H4 = H4(i);
                    if (H4 != null) {
                        if (F3(H4.b)) {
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

    public final boolean L4() {
        int i;
        int i2;
        int i3;
        int i4;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            if (O3()) {
                int i5 = ln9Var.p0;
                int i6 = ln9Var.q0;
                int i7 = ln9Var.t0;
                int i8 = ln9Var.r0;
                int i9 = ln9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    ml9 X4 = X4(i5, i10);
                    if (X4 != null) {
                        int length = X4.length();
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
            } else if (B3()) {
                ml9 L2 = L2(ln9Var.p0);
                if (L2 != null && Math.max(0, Math.min(Math.min(ln9Var.r0, ln9Var.u0), L2.length())) < Math.max(0, Math.min(Math.max(ln9Var.r0, ln9Var.u0), L2.length()))) {
                    return true;
                }
            } else if (z3()) {
                ml9 v2 = v2(ln9Var.p0);
                if (v2 != null) {
                    int i11 = ln9Var.r0;
                    int i12 = ln9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), v2.length())) < Math.max(0, Math.min(Math.max(i11, i12), v2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean J3 = J3();
                int i13 = ln9Var.p0;
                if (J3) {
                    ml9 r4 = r4(i13);
                    if (r4 != null) {
                        int i14 = ln9Var.r0;
                        int i15 = ln9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), r4.length())) < Math.max(0, Math.min(Math.max(i14, i15), r4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = ln9Var.s0;
                    int i17 = ln9Var.r0;
                    int i18 = ln9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.x4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            jl0 H4 = H4(i19);
                            if (H4 != null) {
                                if (H4.t == 0) {
                                    TL_iv.PageBlock pageBlock = H4.b;
                                    if (!D3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int k2 = k2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = k2;
                                }
                                if (Math.max(0, Math.min(i, k2)) < Math.max(0, Math.min(i2, k2))) {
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
    public final void M1() {
        vn9 vn9Var = this.p3;
        if (vn9Var != null) {
            vn9Var.l();
        }
    }

    public final boolean M3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.M3(int, int, int, int, int):boolean");
    }

    public final int[] M4() {
        ln9 ln9Var = this.v3;
        if (ln9Var != null) {
            int i = ln9Var.p0;
            int i2 = ln9Var.s0;
            if (i >= 0 && i2 >= 0) {
                jl0 H4 = H4(i);
                jl0 H42 = H4(i2);
                if (H4 != null && H42 != null) {
                    ArrayList arrayList = this.t3;
                    int indexOf = arrayList.indexOf(H4);
                    int indexOf2 = arrayList.indexOf(H42);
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
    public final void N1() {
        vn9 vn9Var = this.p3;
        if (vn9Var != null) {
            vn9Var.I();
        }
        G4();
    }

    public final boolean N3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            ml9 X4 = X4(i2, i9);
            if (X4 != null) {
                int length = X4.length();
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
                } else if ((X4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void N4(ml9 ml9Var) {
        ml9Var.d2 = this.r3;
        ml9Var.E(new b92(this, (byte) 4));
    }

    @Override
    public final void O1(od9 od9Var) {
        vn9 vn9Var = this.p3;
        if (vn9Var != null && od9Var != null) {
            View view = od9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.b4 = vn9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean O3() {
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            int i = ln9Var.p0;
            int i2 = ln9Var.s0;
            jl0 H4 = H4(i);
            if (i == i2 && H4 != null && (H4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O4(defpackage.gr9 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.O4(gr9):void");
    }

    @Override
    public final void P1(od9 od9Var) {
        jl0 jl0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (jl0Var != null) {
            km9 km9Var = this.R3;
            if (km9Var != null) {
                km9Var.d();
            }
            z4(jl0Var);
            km9 km9Var2 = this.R3;
            if (km9Var2 != null) {
                km9Var2.h();
            }
            vn9 vn9Var = this.p3;
            if (vn9Var != null) {
                vn9Var.onContentChanged();
            }
        } else if (od9Var != null) {
            View view = od9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void P2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        by5 by5Var = this.r4;
        if (by5Var != null) {
            this.r4 = null;
            by5Var.v();
        }
        gr9 gr9Var = this.q4;
        if (gr9Var != null) {
            LinkedHashSet linkedHashSet = gr9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                gr9Var.w.invalidate();
                gr9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean P3() {
        sr srVar = yg7.s1(this.n3).l4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += U3((jl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList c3 = c3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = c3.size() + obj.b;
        for (int i3 = 0; i3 < c3.size(); i3++) {
            lm9.b((TL_iv.PageBlock) c3.get(i3), 1, obj);
        }
        if (obj.a > srVar.h0.f() || obj.b > srVar.i0.f() || obj.c > srVar.j0.f() || obj.d > srVar.k0.f() || obj.e > srVar.l0.f()) {
            return false;
        }
        return true;
    }

    public final tr9 P4() {
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            int i = ln9Var.p0;
            int i2 = ln9Var.s0;
            jl0 H4 = H4(i);
            if (i == i2 && H4 != null && D3(H4.b)) {
                return x2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Q1(od9 od9Var) {
        int b;
        bec G;
        jl0 jl0Var = null;
        if (od9Var != null && (b = od9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof jl0) {
                jl0Var = (jl0) obj;
            }
        }
        this.a4 = jl0Var;
        this.b4 = false;
        vn9 vn9Var = this.p3;
        if (vn9Var != null) {
            vn9Var.f();
        }
    }

    public final Editable Q4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (A3(H4(i))) {
                ml9 L2 = L2(i);
                if (L2 != null) {
                    return L2.getText();
                }
                return null;
            } else if (J3()) {
                ml9 r4 = r4(i);
                if (r4 != null) {
                    return r4.getText();
                }
                return null;
            } else {
                jl0 H4 = H4(i);
                if (H4 != null && D3(H4.b)) {
                    int k2 = k2(i);
                    if (cn9.g(i2, i4, k2, 0) < my6.A(i2, i4, k2, 0)) {
                        tr9 x2 = x2(i);
                        if (x2 != null) {
                            return x2.getEditText().getText();
                        }
                        return tr9.z(H4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock R4(defpackage.jl0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.R4(jl0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final ml9 S2() {
        View findFocus = findFocus();
        if (findFocus instanceof ml9) {
            return (ml9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tr9) {
                return ((tr9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] S3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 < size) {
                int length = tr9.y(((jl0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, tr9.y(((jl0) this.V3.get(size2)).b).length()};
            }
        }
    }

    public final boolean S4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.S4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean T1(jl0 jl0Var, jl0 jl0Var2, int i) {
        float f;
        if (D3(jl0Var.b)) {
            TL_iv.PageBlock pageBlock = jl0Var2.b;
            ArrayList arrayList = jl0Var2.k;
            if (D3(pageBlock)) {
                View J1 = J1(jl0Var2);
                if (J1 instanceof tr9) {
                    ml9 editText = ((tr9) J1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = tr9.z(jl0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (F3(jl0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = sx3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        tr9.b(jl0Var.b, editText.getText());
                        jl0Var2.b = jl0Var.b;
                        jl0Var2.c = jl0Var.c;
                        jl0Var2.d = jl0Var.d;
                        jl0Var2.e = jl0Var.e;
                        jl0Var2.f = jl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(jl0Var.k);
                        this.t3.remove(i - 1);
                        A2();
                        A4();
                        j5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final jl0 T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tr9) {
                tr9 tr9Var = (tr9) childAt;
                if (tr9Var.getEditText().isFocused() || (tr9Var.l() && tr9Var.h.isFocused())) {
                    return tr9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int T3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 < arrayList.size()) {
                jl0 jl0Var = (jl0) arrayList.get(i3);
                if (A3(jl0Var)) {
                    i2++;
                } else if (jl0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void T4(View view) {
        od9 U;
        int b;
        if (view != null && this.h3 != null && this.k3 && (U = U(view)) != null && (b = U.b()) >= 0 && this.g3.H(b) >= 0) {
            this.I3 = true;
            ln9 ln9Var = this.v3;
            if (ln9Var.w()) {
                ln9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.h3.s(U);
        }
    }

    public final void U1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.U1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final gr9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof ml9) {
            return X2((ml9) findFocus);
        }
        return null;
    }

    public final void U4(jl0 jl0Var, m47 m47Var, ks6 ks6Var) {
        float f;
        bp9 bp9Var = (bp9) this.h4.remove(m47Var);
        if (bp9Var != null) {
            bp9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        wo9 wo9Var = (wo9) identityHashMap.remove(m47Var);
        if (wo9Var != null) {
            wo9Var.a();
        }
        m47Var.a = (byte) 1;
        m47Var.f = 0.0f;
        wo9 wo9Var2 = new wo9(this.n3, ks6Var, new no3((ViewGroup) this, (Object) m47Var, (Object) jl0Var, (byte) 29));
        identityHashMap.put(m47Var, wo9Var2);
        if (!wo9Var2.f && !wo9Var2.h && !wo9Var2.n) {
            wo9Var2.f = true;
            int i = ks6Var.F;
            int i2 = ks6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(ks6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            okc okcVar = null;
            r8 = null;
            ArrayList arrayList = null;
            okcVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = ks6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                okc okcVar2 = new okc();
                okcVar2.a = 0L;
                okcVar2.d = 0.0f;
                long j = 3000;
                okcVar2.b = Math.min(3000L, ks6Var.t);
                while (true) {
                    long j2 = okcVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            okcVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        okcVar2.b = 3000L;
                        break;
                    }
                }
                okcVar2.e = (float) j;
                okcVar2.f = 1;
                okcVar2.g = 0;
                okcVar2.o = ks6Var.I;
                okcVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                okcVar2.r = j;
                okcVar2.n = 30;
                okcVar2.v = j;
                okcVar2.A = ks6Var.o;
                String str = ks6Var.k;
                if (str != null) {
                    okcVar2.B = str;
                    ArrayList arrayList2 = ks6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = ks6Var.q;
                    }
                    okcVar2.G = arrayList;
                } else {
                    okcVar2.B = ks6Var.j;
                    okcVar2.G = ks6Var.p;
                }
                okcVar2.I = true;
                cs6 cs6Var = ks6Var.A;
                if (cs6Var != null) {
                    int i5 = cs6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * cs6Var.e);
                    i2 = (int) (i2 * cs6Var.f);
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
                okcVar2.k = i7;
                okcVar2.h = i7;
                okcVar2.l = i8;
                okcVar2.i = i8;
                okcVar2.m = -1;
                okcVar2.t = true;
                okcVar2.c = 0L;
                okcVar = okcVar2;
            }
            wo9Var2.d = okcVar;
            if (okcVar != null && okcVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(pe4.A(4), "rich_anim_" + lka.p() + ".mp4").getAbsolutePath();
                wo9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                s87 s87Var = new s87(wo9Var2.a, tL_message, null, false, false);
                wo9Var2.c = s87Var;
                s87Var.r0 = wo9Var2.d;
                ds7 f4 = ds7.f(wo9Var2.a);
                f4.a(wo9Var2, ds7.a2);
                f4.a(wo9Var2, ds7.b2);
                f4.a(wo9Var2, ds7.c2);
                MediaController.y().i0(wo9Var2.c, false, false, false);
                return;
            }
            wo9Var2.b();
        }
    }

    public final TLRPC.Document V2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.t3.size(); i3++) {
            for (m47 m47Var : U3((jl0) this.t3.get(i3))) {
                if (m47Var != null && (document = m47Var.h) != null && document.id == j) {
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
        HashMap hashMap = vo9.a;
        synchronized (vo9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) vo9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void V4(jl0 jl0Var, m47 m47Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        bp9 bp9Var = (bp9) identityHashMap.remove(m47Var);
        if (bp9Var != null) {
            bp9Var.b();
        }
        bp9 bp9Var2 = new bp9(this.n3, str, z, i, i2, i3, new kn9(this, m47Var, jl0Var));
        identityHashMap.put(m47Var, bp9Var2);
        bp9Var2.d();
    }

    public final void W1(jl0 jl0Var, ks6 ks6Var) {
        TL_iv.PageBlock pageblockvideo;
        xn9 xn9Var;
        if (jl0Var != null && G3(jl0Var.b)) {
            String str = ks6Var.h;
            if (str == null) {
                str = ks6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                km9 km9Var = this.R3;
                if (km9Var != null) {
                    km9Var.d();
                }
                m47 X3 = X3(ks6Var, str2);
                boolean c = wo9.c(ks6Var);
                if (!ks6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (E3(jl0Var.b)) {
                    j3(jl0Var.b).add(pageblockvideo);
                    ArrayList arrayList = jl0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        jl0Var.h = arrayList;
                    }
                    arrayList.add(X3);
                } else {
                    m47 m47Var = jl0Var.g;
                    if (m47Var != null && m47Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = jl0Var.b.caption;
                        sk9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(jl0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        jl0Var.h = arrayList3;
                        arrayList3.add(jl0Var.g);
                        jl0Var.h.add(X3);
                        jl0Var.g = null;
                        jl0Var.b = pageblockcollage;
                    } else {
                        jl0Var.b = pageblockvideo;
                        jl0Var.g = X3;
                    }
                }
                this.g3.O(false);
                v4(jl0Var);
                if (c) {
                    U4(jl0Var, X3, ks6Var);
                    xn9Var = this;
                } else {
                    xn9Var = this;
                    xn9Var.V4(jl0Var, X3, str2, ks6Var.b, ks6Var.F, ks6Var.G, ks6Var.E);
                }
                km9 km9Var2 = xn9Var.R3;
                if (km9Var2 != null) {
                    km9Var2.h();
                }
                xn9Var.p3.onContentChanged();
            }
        }
    }

    public final int W2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            jl0 jl0Var = (jl0) arrayList.get(i);
            if (!jl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    jl0 jl0Var2 = (jl0) arrayList.get(i5);
                    if (A3(jl0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) jl0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (jl0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    if (!H3(pageBlock) || o3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable W4(jl0 jl0Var) {
        View J1 = J1(jl0Var);
        if (J1 instanceof tr9) {
            return ((tr9) J1).getEditText().getText();
        }
        return tr9.z(jl0Var.b);
    }

    public final void X1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            km9 km9Var = this.R3;
            if (km9Var != null) {
                km9Var.d();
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
            Z2(arrayList4, richMessage.blocks, this.u3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    D4((jl0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.t3;
                int size = arrayList5.size();
                jl0 T2 = T2();
                if (T2 != null && (indexOf = arrayList5.indexOf(T2)) >= 0) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && tr9.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                Z3();
                A4();
                this.g3.O(false);
                km9 km9Var2 = this.R3;
                if (km9Var2 != null) {
                    km9Var2.h();
                }
                vn9 vn9Var = this.p3;
                if (vn9Var != null) {
                    vn9Var.onContentChanged();
                }
            }
        }
    }

    public final ml9 X4(int i, int i2) {
        View J4 = J4(i);
        if (!(J4 instanceof gr9)) {
            return null;
        }
        return ((gr9) J4).n(i2);
    }

    public final jl0 Y1(jl0 jl0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            jl0 jl0Var2 = (jl0) arrayList.get(i2);
            if (jl0Var2.t != 0) {
                return jl0Var2;
            }
            return null;
        }
        return null;
    }

    public final void Y2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tr9) {
                tr9 tr9Var = (tr9) childAt;
                tr9Var.f.L();
                tr9Var.h.L();
            } else if (childAt instanceof tk9) {
                ((tk9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof al9) {
                ((al9) childAt).getEditText().L();
            }
        }
    }

    public final jl0 Y3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                jl0 jl0Var = (jl0) arrayList.get(i);
                if (!jl0Var.i) {
                    if (jl0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = jl0Var.b;
                        if (H3(pageBlock) && !o3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return jl0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean Z1(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.Z1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void Z3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                jl0 jl0Var = (jl0) arrayList.get(i);
                if (!jl0Var.k.isEmpty() && tr9.n(jl0Var.b)) {
                    long a = wk9.a();
                    TL_iv.RichText h = tr9.h(jl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.u3.put(Long.valueOf(a), h);
                    }
                    jl0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = jl0Var.b.text;
                    jl0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void a2() {
        tr9 tr9Var;
        jl0 jl0Var;
        qr9 qr9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof tr9) && (jl0Var = (tr9Var = (tr9) childAt).y) != null && (qr9Var = tr9Var.E) != null) {
                tr9Var.d(jl0Var, qr9Var, tr9Var.F);
            }
        }
    }

    public final void a4(jl0 jl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf < 0) {
            return;
        }
        km9 km9Var = this.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        jl0 jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
        jl0Var2.k.addAll(jl0Var.k);
        arrayList.add(indexOf + 1, jl0Var2);
        A4();
        this.g3.O(false);
        km9 km9Var2 = this.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        post(new rm9(this, jl0Var2, (byte) 24));
    }

    public final void a5() {
        boolean z;
        int[] K4 = K4();
        if (K4 != null) {
            int i = K4[0];
            int i2 = K4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 < arrayList.size() && i <= i2) {
                    km9 km9Var = this.R3;
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    if (K3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            jl0 jl0Var = (jl0) arrayList.get(i3);
                            boolean z2 = jl0Var.i;
                            ArrayList arrayList2 = jl0Var.k;
                            if (!z2 && !A3(jl0Var)) {
                                if (tr9.n(jl0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = jl0Var.b.text;
                                    jl0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    ig4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = wk9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            jl0 jl0Var2 = (jl0) arrayList.get(i4);
                            boolean z3 = jl0Var2.i;
                            ArrayList arrayList3 = jl0Var2.k;
                            if (!z3 && !A3(jl0Var2)) {
                                if (tr9.n(jl0Var2.b)) {
                                    long a2 = wk9.a();
                                    TL_iv.RichText h = tr9.h(jl0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.u3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = jl0Var2.b.text;
                                    jl0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    A2();
                    Z3();
                    A4();
                    ln9 ln9Var = this.v3;
                    if (ln9Var != null && ln9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jl0 jl0Var3 = (jl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    jl0 jl0Var4 = (jl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.g3.O(false);
                    km9 km9Var2 = this.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                    if (z) {
                        post(new ab8(this, jl0Var3, jl0Var4, (byte) 27));
                    } else {
                        post(new rm9(this, jl0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean b2(int i, int i2) {
        ln9 ln9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] S3 = S3(max);
            int[] S32 = S3(max2);
            jl0 jl0Var = (jl0) this.V3.get(S3[0]);
            if (S3[0] != S32[0] && max != max2) {
                View J1 = J1(jl0Var);
                View J12 = J1(this.V3.get(S32[0]));
                if ((J1 instanceof tr9) && (J12 instanceof tr9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        ln9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        ln9Var.W(i3, tr9.y(((jl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    tr9 tr9Var = (tr9) J1;
                    int length = tr9Var.getEditText().length();
                    if (S3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!ln9Var.i0(tr9Var, 0, S3[1], length)) {
                        tr9Var.A();
                        return true;
                    }
                    ln9Var.a0(0, S32[1], (tr9) J12);
                    return true;
                }
            } else {
                View J13 = J1(jl0Var);
                if (J13 instanceof tr9) {
                    tr9 tr9Var2 = (tr9) J13;
                    tr9Var2.A();
                    ml9 editText = tr9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(S3[1], length2), Math.min(S32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList b3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        xn9 xn9Var;
        int i4;
        int i5;
        xn9 xn9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            jl0 jl0Var = (jl0) arrayList2.get(i6);
            boolean z3 = jl0Var.i;
            ArrayList arrayList3 = jl0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    jl0 jl0Var2 = (jl0) arrayList2.get(i7);
                    if (jl0Var2.k.size() <= i3 || ((Long) jl0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> b3 = this.b3(i6, i7, i3 + 1, true);
                if (b3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (b3.size() == 1 && (b3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (b3.get(0).text != null) {
                            textempty = b3.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = b3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (A3(jl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int T3 = this.T3(i6);
                pageblockdetails.blocks = this.b3(i6 + 1, Math.min(T3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = T3 + 1;
            } else {
                int i8 = jl0Var.c;
                if (i8 <= 0) {
                    M2(jl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    xn9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (jl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        xn9Var = this;
                    } else {
                        z2 = false;
                        xn9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock m2 = xn9Var.m2(i6, i8, i4, i5, z2, iArr);
                    xn9Var2 = xn9Var;
                    if (m2 != null) {
                        arrayList.add(m2);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = xn9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) z00.g(1, arrayList))) {
                ig4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean b4(defpackage.jl0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.b4(jl0, boolean):boolean");
    }

    public final void b5(defpackage.jl0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.b5(jl0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    public final void c2() {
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
                jl0 jl0Var = (jl0) arrayList6.get(i8);
                ArrayList arrayList7 = jl0Var.j;
                ArrayList arrayList8 = jl0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (jl0Var.i) {
                    if (!arrayList.isEmpty()) {
                        ig4.v(1, arrayList);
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
                        arrayList7.add((wk9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, jl0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (jl0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(wk9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && H3(jl0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(jl0Var.a));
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
                    if (A3(jl0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) jl0Var.b).open;
                        wk9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (tr9.n(jl0Var.b)) {
                        wk9.a();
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

    public final ArrayList c3() {
        return b3(0, this.t3.size(), 0, false);
    }

    public final boolean c4(defpackage.jl0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.c4(jl0, boolean):boolean");
    }

    public final boolean c5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.c5():boolean");
    }

    public final void d2(s87 s87Var) {
        TLRPC.Document F0;
        String str;
        if (s87Var != null && (F0 = s87Var.F0()) != null) {
            km9 km9Var = this.R3;
            if (km9Var != null) {
                km9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            jl0 jl0Var = new jl0(pageblockaudio, 0, 0);
            m47 m47Var = new m47();
            jl0Var.g = m47Var;
            m47Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = s87Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                m47 m47Var2 = jl0Var.g;
                m47Var2.i = F0;
                m47Var2.e = str;
                m47Var2.a = (byte) 1;
                m47Var2.f = 0.0f;
            } else {
                m47Var.h = F0;
                m47Var.i = F0;
                m47Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            x3(jl0Var);
            if (z) {
                m47 m47Var3 = jl0Var.g;
                String str2 = m47Var3.e;
                IdentityHashMap identityHashMap = this.h4;
                bp9 bp9Var = (bp9) identityHashMap.remove(m47Var3);
                if (bp9Var != null) {
                    bp9Var.b();
                }
                bp9 bp9Var2 = new bp9(this.n3, str2, F0, new jn9(this, m47Var3, jl0Var));
                identityHashMap.put(m47Var3, bp9Var2);
                bp9Var2.d();
            }
            km9 km9Var2 = this.R3;
            if (km9Var2 != null) {
                km9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final boolean d3() {
        jl0 jl0Var;
        ArrayList arrayList = this.t3;
        if (arrayList.isEmpty()) {
            jl0Var = null;
        } else {
            jl0Var = (jl0) z00.g(1, arrayList);
        }
        if (jl0Var != null && !H3(jl0Var.b) && !jl0Var.i && !A3(jl0Var) && !N2(jl0Var.b)) {
            if (!(J1(jl0Var) instanceof tr9)) {
                return false;
            }
            h3(jl0Var);
            return true;
        }
        km9 km9Var = this.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        jl0 jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(jl0Var2);
        this.g3.O(false);
        km9 km9Var2 = this.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        post(new rm9(this, jl0Var2, (byte) 20));
        return true;
    }

    public final void d4() {
        if (this.Q3) {
            return;
        }
        km9 km9Var = this.R3;
        if (km9Var != null) {
            km9Var.h();
        }
        this.p3.d();
        w4();
    }

    public final boolean d5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.d5(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        jl0 jl0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        jl0 jl0Var2;
        jl0 jl0Var3;
        float f;
        jl0 jl0Var4;
        boolean z;
        jl0 jl0Var5;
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
                    jl0Var5 = (jl0) arrayList.get(S);
                } else {
                    jl0Var5 = null;
                }
                if (jl0Var5 != null) {
                    ArrayList arrayList3 = jl0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    jg9 jg9Var = new jg9(this);
                    this.y4 = jg9Var;
                    jg9Var.a(null, null, null, this.o3, 1);
                    k4f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    jl0 jl0Var6 = null;
                    jl0 jl0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            if (S2 >= 0 && S2 < arrayList.size()) {
                                jl0Var = (jl0) arrayList.get(S2);
                            } else {
                                jl0Var = null;
                            }
                            if (jl0Var != null) {
                                ArrayList arrayList4 = jl0Var.k;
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
                            jl0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int s4 = s4(i6, jl0Var6, true);
                            l2 = l;
                            int s42 = s4(i6, jl0Var7, false);
                            if (f4 - f2 <= ol.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = ol.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = ol.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = my6.x(16.0f, getWidth(), M);
                                if (x - M2 > ol.M(8.0f)) {
                                    float floor = (float) Math.floor(lka.T0 / 3.0f);
                                    RectF rectF = ol.P;
                                    rectF.set(M2, s4 + f2, x, f4 - s42);
                                    jl0Var2 = jl0Var6;
                                    jl0Var3 = jl0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            jl0Var2 = jl0Var6;
                            jl0Var3 = jl0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            jl0Var2 = jl0Var6;
                            jl0Var3 = jl0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                jl0Var4 = jl0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                jl0Var4 = jl0Var2;
                                z = z2;
                            }
                            if (jl0Var != null && jl0Var == this.a4) {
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
                            jl0Var7 = jl0Var;
                        } else {
                            jl0Var7 = jl0Var3;
                            f3 = f;
                            jl0Var4 = jl0Var2;
                        }
                        i7++;
                        jl0Var6 = jl0Var4;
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

    public final void e2(String str) {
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
            f2(tL_document, str);
        }
    }

    public final void e3(jl0 jl0Var, boolean z) {
        int i;
        View J1 = J1(jl0Var);
        if (J1 instanceof yq9) {
            ml9 ml9Var = ((yq9) J1).r;
            ml9Var.P();
            if (z) {
                i = ml9Var.length();
            } else {
                i = 0;
            }
            ml9Var.setSelection(i);
            return;
        }
        f3(jl0Var, z);
    }

    public final void e4() {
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
        ml9 X4;
        int length5;
        int g5;
        int A6;
        boolean O3 = O3();
        ln9 ln9Var = this.v3;
        if (O3) {
            int i = ln9Var.p0;
            int i2 = ln9Var.q0;
            if (i2 == ln9Var.t0 && (X4 = X4(i, i2)) != null && (g5 = cn9.g(ln9Var.r0, ln9Var.u0, (length5 = X4.length()), 0)) < (A6 = my6.A(ln9Var.r0, ln9Var.u0, length5, 0))) {
                km9 km9Var = this.R3;
                if (km9Var != null) {
                    km9Var.d();
                }
                if (vr9.h(X4.getText(), g5, A6)) {
                    vr9.n(X4.getText(), g5, A6);
                    X4.f();
                    n4(i, i2);
                    km9 km9Var2 = this.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                    w4();
                }
                X4.V1 = g5;
                X4.W1 = A6;
                X4.D();
            }
        } else if (B3()) {
            int i3 = ln9Var.p0;
            ml9 L2 = L2(i3);
            if (L2 != null && (g4 = cn9.g(ln9Var.r0, ln9Var.u0, (length4 = L2.length()), 0)) < (A5 = my6.A(ln9Var.r0, ln9Var.u0, length4, 0))) {
                km9 km9Var3 = this.R3;
                if (km9Var3 != null) {
                    km9Var3.d();
                }
                if (vr9.h(L2.getText(), g4, A5)) {
                    vr9.n(L2.getText(), g4, A5);
                    L2.f();
                    l4(i3);
                    km9 km9Var4 = this.R3;
                    if (km9Var4 != null) {
                        km9Var4.h();
                    }
                    w4();
                }
                L2.V1 = g4;
                L2.W1 = A5;
                L2.D();
            }
        } else if (z3()) {
            int i4 = ln9Var.p0;
            ml9 v2 = v2(i4);
            if (v2 != null && (g3 = cn9.g(ln9Var.r0, ln9Var.u0, (length3 = v2.length()), 0)) < (A3 = my6.A(ln9Var.r0, ln9Var.u0, length3, 0))) {
                km9 km9Var5 = this.R3;
                if (km9Var5 != null) {
                    km9Var5.d();
                }
                if (vr9.h(v2.getText(), g3, A3)) {
                    vr9.n(v2.getText(), g3, A3);
                    v2.f();
                    k4(i4);
                    km9 km9Var6 = this.R3;
                    if (km9Var6 != null) {
                        km9Var6.h();
                    }
                    w4();
                }
                v2.V1 = g3;
                v2.W1 = A3;
                v2.D();
            }
        } else if (J3()) {
            int i5 = ln9Var.p0;
            ml9 r4 = r4(i5);
            if (r4 != null && (g2 = cn9.g(ln9Var.r0, ln9Var.u0, (length2 = r4.length()), 0)) < (A2 = my6.A(ln9Var.r0, ln9Var.u0, length2, 0))) {
                km9 km9Var7 = this.R3;
                if (km9Var7 != null) {
                    km9Var7.d();
                }
                if (vr9.h(r4.getText(), g2, A2)) {
                    vr9.n(r4.getText(), g2, A2);
                    r4.f();
                    m4(i5);
                    km9 km9Var8 = this.R3;
                    if (km9Var8 != null) {
                        km9Var8.h();
                    }
                    w4();
                }
                r4.V1 = g2;
                r4.W1 = A2;
                r4.D();
            }
        } else {
            tr9 P4 = P4();
            if (P4 == null || (g = cn9.g(ln9Var.r0, ln9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = my6.A(ln9Var.r0, ln9Var.u0, length, 0))) {
                return;
            }
            km9 km9Var9 = this.R3;
            if (km9Var9 != null) {
                km9Var9.d();
            }
            if (vr9.h(P4.getEditText().getText(), g, A)) {
                vr9.n(P4.getEditText().getText(), g, A);
                P4.getEditText().f();
                P4.w();
                km9 km9Var10 = this.R3;
                if (km9Var10 != null) {
                    km9Var10.h();
                }
                w4();
            }
            ml9 editText = P4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            P4.getEditText().D();
        }
    }

    public final void e5(jl0 jl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (jl0Var == null) {
            jl0Var = h5();
        }
        jl0 jl0Var2 = jl0Var;
        if (jl0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.t3;
            if (arrayList.indexOf(jl0Var2) >= 0 && !A3(jl0Var2) && !jl0Var2.i) {
                TL_iv.PageBlock pageBlock2 = jl0Var2.b;
                if (pageBlock != pageBlock2 && D3(pageBlock2) && D3(pageBlock)) {
                    tr9 x2 = x2(arrayList.indexOf(jl0Var2));
                    if (x2 != null) {
                        z3 = x2.getEditText().getText();
                    } else {
                        z3 = tr9.z(jl0Var2.b);
                    }
                    tr9.b(pageBlock, z3);
                    TL_iv.RichText h = tr9.h(jl0Var2.b);
                    if (h != null && tr9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                b5(jl0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void f2(TLRPC.Document document, String str) {
        if (document != null) {
            km9 km9Var = this.R3;
            if (km9Var != null) {
                km9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            jl0 jl0Var = new jl0(pageblockdocument, 0, 0);
            m47 m47Var = new m47();
            jl0Var.g = m47Var;
            m47Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && cq1.t(str)) {
                    m47 m47Var2 = jl0Var.g;
                    m47Var2.h = document;
                    m47Var2.e = str;
                    m47Var2.a = (byte) 1;
                    m47Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                m47Var.h = document;
                m47Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            x3(jl0Var);
            if (z) {
                m47 m47Var3 = jl0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                bp9 bp9Var = (bp9) identityHashMap.remove(m47Var3);
                if (bp9Var != null) {
                    bp9Var.b();
                }
                bp9 bp9Var2 = new bp9(this.n3, str, document, new in9(this, m47Var3, jl0Var, str));
                identityHashMap.put(m47Var3, bp9Var2);
                bp9Var2.d();
            }
            km9 km9Var2 = this.R3;
            if (km9Var2 != null) {
                km9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void f3(jl0 jl0Var, boolean z) {
        View J1 = J1(jl0Var);
        if (J1 instanceof gr9) {
            gr9 gr9Var = (gr9) J1;
            ml9 ml9Var = gr9Var.r;
            wob wobVar = gr9Var.G;
            if (wobVar != null) {
                if (!z) {
                    ml9Var.P();
                    ml9Var.setSelection(0);
                    return;
                } else if (!wobVar.g.isEmpty()) {
                    jr9 m = gr9Var.w.m((TL_iv.pageTableCell) z00.g(1, gr9Var.G.g));
                    if (m != null) {
                        ml9 ml9Var2 = m.a;
                        ml9Var2.P();
                        ml9Var2.setSelection(ml9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (J1 instanceof tr9)) {
            tr9 tr9Var = (tr9) J1;
            if (tr9Var.l()) {
                tr9Var.f();
                return;
            }
        }
        ml9 V3 = V3(J1);
        if (V3 == null) {
            g3(jl0Var);
            return;
        }
        V3.P();
        if (z) {
            V3.setSelection(V3.length());
        }
    }

    public final void f4(int i) {
        int i2;
        km9 km9Var;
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
        km9 km9Var2;
        int i10;
        int i11;
        int i12;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            boolean O3 = O3();
            vn9 vn9Var = this.p3;
            int i13 = 0;
            if (O3) {
                int i14 = ln9Var.p0;
                int i15 = ln9Var.q0;
                int i16 = ln9Var.t0;
                int i17 = ln9Var.r0;
                int i18 = ln9Var.u0;
                boolean N3 = N3(i, i14, i15, i17, i16, i18);
                if (!N3) {
                    i9 = z2(i);
                } else {
                    i9 = 0;
                }
                km9 km9Var3 = this.R3;
                if (km9Var3 != null) {
                    km9Var3.d();
                }
                this.Q3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    ml9 X4 = X4(i14, i19);
                    if (X4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = X4.length();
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
                            if (!N3) {
                                if (i9 != 0) {
                                    X4.b(i9, max, max2);
                                }
                                X4.a(i, max, max2);
                            } else {
                                X4.b(i, max, max2);
                            }
                            X4.f();
                            X4.requestLayout();
                            n4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.Q3 = false;
                if (z5 && (km9Var2 = this.R3) != null) {
                    km9Var2.h();
                }
                vn9Var.d();
                if (z5) {
                    w4();
                }
            } else if (B3()) {
                int i21 = ln9Var.p0;
                ml9 L2 = L2(i21);
                if (L2 != null && (g3 = cn9.g(ln9Var.r0, ln9Var.u0, (length3 = L2.length()), 0)) < (A3 = my6.A(ln9Var.r0, ln9Var.u0, length3, 0))) {
                    if ((L2.c(g3, A3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    km9 km9Var4 = this.R3;
                    if (km9Var4 != null) {
                        km9Var4.d();
                    }
                    this.Q3 = true;
                    if (z4) {
                        int z22 = z2(i);
                        if (z22 != 0) {
                            L2.b(z22, g3, A3);
                        }
                        L2.a(i, g3, A3);
                    } else {
                        L2.b(i, g3, A3);
                    }
                    this.Q3 = false;
                    l4(i21);
                    L2.f();
                    L2.requestLayout();
                    km9 km9Var5 = this.R3;
                    if (km9Var5 != null) {
                        km9Var5.h();
                    }
                    vn9Var.d();
                    w4();
                }
            } else if (z3()) {
                int i22 = ln9Var.p0;
                ml9 v2 = v2(i22);
                if (v2 != null && (g2 = cn9.g(ln9Var.r0, ln9Var.u0, (length2 = v2.length()), 0)) < (A2 = my6.A(ln9Var.r0, ln9Var.u0, length2, 0))) {
                    if ((v2.c(g2, A2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = z2(i);
                    } else {
                        i8 = 0;
                    }
                    km9 km9Var6 = this.R3;
                    if (km9Var6 != null) {
                        km9Var6.d();
                    }
                    this.Q3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            v2.b(i8, g2, A2);
                        }
                        v2.a(i, g2, A2);
                    } else {
                        v2.b(i, g2, A2);
                    }
                    v2.f();
                    v2.requestLayout();
                    k4(i22);
                    this.Q3 = false;
                    km9 km9Var7 = this.R3;
                    if (km9Var7 != null) {
                        km9Var7.h();
                    }
                    vn9Var.d();
                    w4();
                }
            } else {
                boolean J3 = J3();
                int i23 = ln9Var.p0;
                if (J3) {
                    ml9 r4 = r4(i23);
                    if (r4 != null && (g = cn9.g(ln9Var.r0, ln9Var.u0, (length = r4.length()), 0)) < (A = my6.A(ln9Var.r0, ln9Var.u0, length, 0))) {
                        if ((r4.c(g, A) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = z2(i);
                        } else {
                            i7 = 0;
                        }
                        km9 km9Var8 = this.R3;
                        if (km9Var8 != null) {
                            km9Var8.d();
                        }
                        this.Q3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                r4.b(i7, g, A);
                            }
                            r4.a(i, g, A);
                        } else {
                            r4.b(i, g, A);
                        }
                        r4.f();
                        r4.requestLayout();
                        m4(i23);
                        this.Q3 = false;
                        km9 km9Var9 = this.R3;
                        if (km9Var9 != null) {
                            km9Var9.h();
                        }
                        vn9Var.d();
                        w4();
                        return;
                    }
                    return;
                }
                int i24 = ln9Var.s0;
                int i25 = ln9Var.r0;
                int i26 = ln9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.x4.size()) {
                    int i27 = i;
                    boolean M3 = M3(i27, i23, i25, i24, i26);
                    boolean z6 = !M3;
                    if (!M3) {
                        i2 = z2(i27);
                    } else {
                        i2 = 0;
                    }
                    km9 km9Var10 = this.R3;
                    if (km9Var10 != null) {
                        km9Var10.d();
                    }
                    this.Q3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        jl0 H4 = H4(i28);
                        if (H4 != null) {
                            TL_iv.PageBlock pageBlock = H4.b;
                            if (D3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int k2 = k2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = k2;
                                }
                                int max3 = Math.max(i13, Math.min(i4, k2));
                                int max4 = Math.max(i13, Math.min(i5, k2));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    tr9 x2 = x2(i28);
                                    if (x2 != null) {
                                        cp4 styleDelegate = x2.getStyleDelegate();
                                        if (!M3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        x2.getEditText().f();
                                        x2.getEditText().requestLayout();
                                        x2.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tr9.z(H4.b));
                                        if (!M3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            vr9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        vr9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        tr9.b(H4.b, spannableStringBuilder);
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
                    if (z8 && (km9Var = this.R3) != null) {
                        km9Var.h();
                    }
                    vn9Var.d();
                    if (z8) {
                        w4();
                    }
                }
            }
        }
    }

    public final void f5(jl0 jl0Var, TL_iv.PageBlock pageBlock) {
        if (jl0Var == null) {
            jl0Var = h5();
        }
        jl0 jl0Var2 = jl0Var;
        if (jl0Var2 == null) {
            return;
        }
        e5(jl0Var2, pageBlock, jl0Var2.c, jl0Var2.d, jl0Var2.e, jl0Var2.f);
    }

    public final void g2(Uri uri) {
        boolean contains;
        if (uri != null) {
            jl0 jl0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                ue4.g(e, true);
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
            Utilities.e.c(new z55(this, uri, z, str2, i, jl0Var));
        }
    }

    public final void g3(jl0 jl0Var) {
        View J1 = J1(jl0Var);
        if (J1 instanceof tr9) {
            ((tr9) J1).A();
        } else if (J1 instanceof al9) {
            ((al9) J1).d.P();
        }
    }

    public final void g4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.g4(android.view.View):void");
    }

    public final void g5(jl0 jl0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (jl0Var == null) {
            jl0Var = h5();
        }
        jl0 jl0Var2 = jl0Var;
        if (jl0Var2 == null) {
            return;
        }
        if (i == 0) {
            e5(jl0Var2, jl0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, jl0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, jl0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = jl0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && jl0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        e5(jl0Var2, pageBlock, max, i2, z, z2);
    }

    public ml9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof ml9) {
            return (ml9) findFocus;
        }
        return null;
    }

    public mo9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public yrb getTextSelectionHelper() {
        return this.v3;
    }

    public final void h2(ks6 ks6Var) {
        TL_iv.PageBlock pageblockvideo;
        xn9 xn9Var;
        String str = ks6Var.h;
        if (str == null) {
            str = ks6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        km9 km9Var = this.R3;
        if (km9Var != null) {
            km9Var.d();
        }
        boolean c = wo9.c(ks6Var);
        if (!ks6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        jl0 jl0Var = new jl0(pageblockvideo, 0, 0);
        jl0Var.g = X3(ks6Var, str2);
        x3(jl0Var);
        m47 m47Var = jl0Var.g;
        if (c) {
            U4(jl0Var, m47Var, ks6Var);
            xn9Var = this;
        } else {
            xn9Var = this;
            xn9Var.V4(jl0Var, m47Var, str2, ks6Var.b, ks6Var.F, ks6Var.G, ks6Var.E);
        }
        km9 km9Var2 = xn9Var.R3;
        if (km9Var2 != null) {
            km9Var2.h();
        }
        xn9Var.p3.onContentChanged();
    }

    public final void h3(jl0 jl0Var) {
        View J1 = J1(jl0Var);
        if (J1 instanceof tr9) {
            tr9 tr9Var = (tr9) J1;
            tr9Var.A();
            ml9 editText = tr9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (J1 instanceof al9) {
            al9 al9Var = (al9) J1;
            al9Var.d.P();
            ml9 editText2 = al9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void h4() {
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
        ml9 X4;
        int length5;
        int g5;
        int A6;
        boolean O3 = O3();
        vn9 vn9Var = this.p3;
        ln9 ln9Var = this.v3;
        if (O3) {
            int i = ln9Var.p0;
            int i2 = ln9Var.q0;
            if (i2 == ln9Var.t0 && (X4 = X4(i, i2)) != null && (g5 = cn9.g(ln9Var.r0, ln9Var.u0, (length5 = X4.length()), 0)) < (A6 = my6.A(ln9Var.r0, ln9Var.u0, length5, 0))) {
                boolean h = vr9.h(X4.getText(), g5, A6);
                km9 km9Var = this.R3;
                if (h) {
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    vr9.n(X4.getText(), g5, A6);
                    X4.f();
                    n4(i, i2);
                    km9 km9Var2 = this.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                    vn9Var.d();
                    w4();
                    return;
                }
                if (km9Var != null) {
                    km9Var.d();
                }
                if (vr9.g(X4.getText(), g5, A6)) {
                    vr9.m(X4.getText(), g5, A6);
                    X4.f();
                    n4(i, i2);
                    km9 km9Var3 = this.R3;
                    if (km9Var3 != null) {
                        km9Var3.h();
                    }
                    w4();
                }
                X4.V1 = g5;
                X4.W1 = A6;
                r3(false);
                N4(X4);
            }
        } else if (B3()) {
            int i3 = ln9Var.p0;
            ml9 L2 = L2(i3);
            if (L2 != null && (g4 = cn9.g(ln9Var.r0, ln9Var.u0, (length4 = L2.length()), 0)) < (A5 = my6.A(ln9Var.r0, ln9Var.u0, length4, 0))) {
                boolean h2 = vr9.h(L2.getText(), g4, A5);
                km9 km9Var4 = this.R3;
                if (h2) {
                    if (km9Var4 != null) {
                        km9Var4.d();
                    }
                    vr9.n(L2.getText(), g4, A5);
                    L2.f();
                    l4(i3);
                    km9 km9Var5 = this.R3;
                    if (km9Var5 != null) {
                        km9Var5.h();
                    }
                    vn9Var.d();
                    w4();
                    return;
                }
                if (km9Var4 != null) {
                    km9Var4.d();
                }
                if (vr9.g(L2.getText(), g4, A5)) {
                    vr9.m(L2.getText(), g4, A5);
                    L2.f();
                    l4(i3);
                    km9 km9Var6 = this.R3;
                    if (km9Var6 != null) {
                        km9Var6.h();
                    }
                    w4();
                }
                L2.V1 = g4;
                L2.W1 = A5;
                r3(false);
                N4(L2);
            }
        } else if (z3()) {
            int i4 = ln9Var.p0;
            ml9 v2 = v2(i4);
            if (v2 != null && (g3 = cn9.g(ln9Var.r0, ln9Var.u0, (length3 = v2.length()), 0)) < (A3 = my6.A(ln9Var.r0, ln9Var.u0, length3, 0))) {
                boolean h3 = vr9.h(v2.getText(), g3, A3);
                km9 km9Var7 = this.R3;
                if (h3) {
                    if (km9Var7 != null) {
                        km9Var7.d();
                    }
                    vr9.n(v2.getText(), g3, A3);
                    v2.f();
                    k4(i4);
                    km9 km9Var8 = this.R3;
                    if (km9Var8 != null) {
                        km9Var8.h();
                    }
                    vn9Var.d();
                    w4();
                    return;
                }
                if (km9Var7 != null) {
                    km9Var7.d();
                }
                if (vr9.g(v2.getText(), g3, A3)) {
                    vr9.m(v2.getText(), g3, A3);
                    v2.f();
                    k4(i4);
                    km9 km9Var9 = this.R3;
                    if (km9Var9 != null) {
                        km9Var9.h();
                    }
                    w4();
                }
                v2.V1 = g3;
                v2.W1 = A3;
                r3(false);
                N4(v2);
            }
        } else if (J3()) {
            int i5 = ln9Var.p0;
            ml9 r4 = r4(i5);
            if (r4 != null && (g2 = cn9.g(ln9Var.r0, ln9Var.u0, (length2 = r4.length()), 0)) < (A2 = my6.A(ln9Var.r0, ln9Var.u0, length2, 0))) {
                boolean h4 = vr9.h(r4.getText(), g2, A2);
                km9 km9Var10 = this.R3;
                if (h4) {
                    if (km9Var10 != null) {
                        km9Var10.d();
                    }
                    vr9.n(r4.getText(), g2, A2);
                    r4.f();
                    m4(i5);
                    km9 km9Var11 = this.R3;
                    if (km9Var11 != null) {
                        km9Var11.h();
                    }
                    vn9Var.d();
                    w4();
                    return;
                }
                if (km9Var10 != null) {
                    km9Var10.d();
                }
                if (vr9.g(r4.getText(), g2, A2)) {
                    vr9.m(r4.getText(), g2, A2);
                    r4.f();
                    m4(i5);
                    km9 km9Var12 = this.R3;
                    if (km9Var12 != null) {
                        km9Var12.h();
                    }
                    w4();
                }
                r4.V1 = g2;
                r4.W1 = A2;
                r3(false);
                N4(r4);
            }
        } else {
            tr9 P4 = P4();
            if (P4 == null || (g = cn9.g(ln9Var.r0, ln9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = my6.A(ln9Var.r0, ln9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = vr9.h(P4.getEditText().getText(), g, A);
            km9 km9Var13 = this.R3;
            if (h5) {
                if (km9Var13 != null) {
                    km9Var13.d();
                }
                vr9.n(P4.getEditText().getText(), g, A);
                P4.getEditText().f();
                P4.w();
                km9 km9Var14 = this.R3;
                if (km9Var14 != null) {
                    km9Var14.h();
                }
                vn9Var.d();
                w4();
                return;
            }
            if (km9Var13 != null) {
                km9Var13.d();
            }
            if (vr9.g(P4.getEditText().getText(), g, A)) {
                vr9.m(P4.getEditText().getText(), g, A);
                P4.getEditText().f();
                P4.w();
                km9 km9Var15 = this.R3;
                if (km9Var15 != null) {
                    km9Var15.h();
                }
                w4();
            }
            ml9 editText = P4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            r3(false);
            N4(P4.getEditText());
        }
    }

    public final jl0 h5() {
        ln9 ln9Var;
        int i;
        jl0 T2 = T2();
        if (T2 == null && (ln9Var = this.v3) != null && ln9Var.w() && (i = ln9Var.p0) == ln9Var.s0) {
            return H4(i);
        }
        return T2;
    }

    public final void i2(gr9 gr9Var) {
        gr9 gr9Var2 = this.q4;
        if (gr9Var2 != null && gr9Var2 != gr9Var) {
            LinkedHashSet linkedHashSet = gr9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                gr9Var2.w.invalidate();
                gr9Var2.v();
            }
        }
        this.q4 = gr9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        gr9Var.setCellSelectionListener(this.u4);
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            ln9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void i3(jl0 jl0Var) {
        View J1 = J1(jl0Var);
        if (J1 instanceof tr9) {
            tr9 tr9Var = (tr9) J1;
            tr9Var.A();
            tr9Var.getEditText().setSelection(0);
        } else if (J1 instanceof al9) {
            al9 al9Var = (al9) J1;
            al9Var.d.P();
            al9Var.getEditText().setSelection(0);
        }
    }

    public final void i4() {
        ml9 editText;
        Runnable nm9Var;
        int length;
        final int g;
        final int A;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w()) {
            if (O3()) {
                int i = ln9Var.p0;
                int i2 = ln9Var.q0;
                if (i2 == ln9Var.t0) {
                    editText = X4(i, i2);
                    nm9Var = new um9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (B3()) {
                int i3 = ln9Var.p0;
                editText = L2(i3);
                nm9Var = new mm9(this, i3, (byte) 0);
            } else if (z3()) {
                int i4 = ln9Var.p0;
                editText = v2(i4);
                nm9Var = new mm9(this, i4, (byte) 1);
            } else if (J3()) {
                int i5 = ln9Var.p0;
                editText = r4(i5);
                nm9Var = new mm9(this, i5, (byte) 2);
            } else {
                tr9 P4 = P4();
                if (P4 != null) {
                    editText = P4.getEditText();
                    nm9Var = new nm9(P4, (byte) 0);
                } else {
                    return;
                }
            }
            final ml9 ml9Var = editText;
            final Runnable runnable = nm9Var;
            if (ml9Var != null && (g = cn9.g(ln9Var.r0, ln9Var.u0, (length = ml9Var.length()), 0)) <= (A = my6.A(ln9Var.r0, ln9Var.u0, length, 0))) {
                Editable text = ml9Var.getText();
                int i6 = lp6.h;
                String str = null;
                if (text != null) {
                    lp6[] lp6VarArr = (lp6[]) text.getSpans(g, A, lp6.class);
                    if (lp6VarArr.length > 0) {
                        str = lp6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = ml9Var.getText().subSequence(g, A).toString();
                }
                final float M = ol.M(lka.R0 + 4);
                int i7 = wtb.G6;
                rtb rtbVar = this.o3;
                final int v0 = wtb.v0(i7, rtbVar);
                j92.o0(getContext(), str, new pic() {
                    @Override
                    public final void a(Object obj) {
                        lp6 a;
                        String str2 = (String) obj;
                        xn9 xn9Var = xn9.this;
                        xn9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = lp6.a(str2, v0, M)) == null) {
                            return;
                        }
                        km9 km9Var = xn9Var.R3;
                        if (km9Var != null) {
                            km9Var.d();
                        }
                        ln9 ln9Var2 = xn9Var.v3;
                        if (ln9Var2 != null) {
                            ln9Var2.e(false);
                        }
                        ml9 ml9Var2 = ml9Var;
                        ml9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = ml9Var2.getText();
                        int max = Math.max(0, Math.min(g, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                        runnable.run();
                        km9 km9Var2 = xn9Var.R3;
                        if (km9Var2 != null) {
                            km9Var2.h();
                        }
                        xn9Var.p3.onContentChanged();
                        int min = Math.min(max + 1, ml9Var2.length());
                        ml9Var2.P();
                        xn9Var.post(new ym9(ml9Var2, min, (byte) 3));
                    }
                }, rtbVar);
            }
        }
    }

    public final void i5(float f, float f2) {
        TL_iv.pageTableCell o;
        gr9 gr9Var = this.q4;
        if (this.J3 && gr9Var != null && this.F3 == gr9Var && (o = gr9Var.o((int) ((f - gr9Var.getLeft()) - getLeft()), (int) ((f2 - gr9Var.getTop()) - getTop()))) != null && o != this.M3) {
            this.M3 = o;
            gr9Var.y(this.L3, o);
        }
    }

    public final on9 j2() {
        int i;
        int i2;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w() && !J3()) {
            jl0 H4 = H4(ln9Var.p0);
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(H4);
            int indexOf2 = arrayList.indexOf(H4(ln9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    jl0 jl0Var = (jl0) arrayList.get(i3);
                    if (jl0Var.i || A3(jl0Var)) {
                        return null;
                    }
                }
                return new on9(this, i, i2, ln9Var.r0, ln9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void j4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.j4():void");
    }

    public final void j5() {
        tr9 tr9Var;
        jl0 jl0Var;
        qr9 qr9Var;
        wc9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof tr9) && (jl0Var = (tr9Var = (tr9) childAt).y) != null && (qr9Var = tr9Var.E) != null) {
                tr9Var.d(jl0Var, qr9Var, tr9Var.F);
            }
        }
        post(new sm9(this, itemAnimator, (byte) 0));
    }

    public final int k2(int i) {
        ml9 L2 = L2(i);
        if (L2 != null) {
            return L2.length();
        }
        tr9 x2 = x2(i);
        if (x2 != null) {
            return x2.getEditText().length();
        }
        jl0 H4 = H4(i);
        if (H4 == null) {
            return 0;
        }
        return tr9.y(H4.b).length();
    }

    public final boolean k3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.k3(android.view.KeyEvent):boolean");
    }

    public final void k4(int i) {
        View J4 = J4(i);
        if (J4 instanceof tk9) {
            ((tk9) J4).b();
        }
    }

    public final void k5(jl0 jl0Var, String str) {
        jl0 jl0Var2;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    km9 km9Var = this.R3;
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    tr9 x2 = x2(this.t3.indexOf(jl0Var));
                    if (x2 != null && (jl0Var2 = x2.y) != null) {
                        x2.J(jl0Var2.b, true);
                        x2.I = null;
                        x2.B();
                    }
                    km9 km9Var2 = this.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                }
            }
        }
    }

    public final TL_iv.RichMessage l2() {
        if (n3()) {
            ArrayList<TL_iv.PageBlock> c3 = c3();
            if (c3.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = c3;
            richMessage.photos = E2();
            richMessage.documents = B2();
            return richMessage;
        }
        return null;
    }

    public final boolean l3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.l3(android.view.MotionEvent):boolean");
    }

    public final void l4(int i) {
        jl0 H4 = H4(i);
        ml9 L2 = L2(i);
        if (A3(H4) && L2 != null) {
            ((TL_iv.pageBlockDetails) H4.b).title = vr9.f(L2.getText());
        }
    }

    public final TL_iv.PageBlock m2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        jl0 jl0Var;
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
            xn9 xn9Var = this;
            ArrayList arrayList2 = xn9Var.t3;
            jl0 jl0Var2 = (jl0) arrayList2.get(i9);
            if (jl0Var2.k.size() > i8 || (i5 = jl0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (jl0Var2.d > 0) {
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
            boolean H3 = H3(jl0Var2.b);
            if (!H3) {
                TL_iv.PageBlock pageBlock = jl0Var2.b;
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
            if (H3) {
                M2(jl0Var2, arrayList3);
            }
            while (i11 < i7) {
                jl0 jl0Var3 = (jl0) arrayList2.get(i11);
                if (jl0Var3.k.size() > i8) {
                    break;
                }
                jl0Var = jl0Var2;
                int i12 = jl0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (H3(jl0Var3.b)) {
                            M2(jl0Var3, arrayList3);
                            i11++;
                            jl0Var2 = jl0Var;
                        }
                    } else {
                        if (jl0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        xn9 xn9Var2 = xn9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock m2 = xn9Var2.m2(i6, i12, i7, i8, z2, iArr2);
                        if (m2 != null) {
                            arrayList.add(m2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        xn9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        jl0Var2 = jl0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            jl0Var = jl0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!H3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = cq1.n(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = jl0Var.e;
                    tL_pageListOrderedItemText.checked = jl0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = jl0Var.e;
                    tL_pageListItemText.checked = jl0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!H3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = cq1.n(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = jl0Var.e;
                        tL_pageListOrderedItemBlocks.checked = jl0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = jl0Var.e;
                        tL_pageListItemBlocks.checked = jl0Var.f;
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

    public final boolean m3(defpackage.gr9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.m3(gr9, int, int):boolean");
    }

    public final void m4(int i) {
        View J4 = J4(i);
        if (J4 instanceof tr9) {
            ((tr9) J4).v();
        }
    }

    public final void m5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.m5(java.lang.CharSequence):void");
    }

    public final boolean n2() {
        ml9 editText;
        int length;
        int g;
        int A;
        Editable text;
        lo9[] lo9VarArr;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w() && ln9Var.p0 == ln9Var.s0) {
            if (O3()) {
                int i = ln9Var.p0;
                int i2 = ln9Var.q0;
                if (i2 == ln9Var.t0) {
                    editText = X4(i, i2);
                    if (editText != null && (g = cn9.g(ln9Var.r0, ln9Var.u0, (length = editText.length()), 0)) < (A = my6.A(ln9Var.r0, ln9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && g < A) {
                            for (lo9 lo9Var : (lo9[]) text.getSpans(g, A, lo9.class)) {
                                if (text.getSpanStart(lo9Var) >= A || text.getSpanEnd(lo9Var) <= g) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(ln9Var.p0);
                } else if (z3()) {
                    editText = v2(ln9Var.p0);
                } else if (J3()) {
                    editText = r4(ln9Var.p0);
                } else {
                    tr9 P4 = P4();
                    if (P4 != null) {
                        editText = P4.getEditText();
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

    public final boolean n3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.n3():boolean");
    }

    public final void n4(int i, int i2) {
        jr9 m;
        View J4 = J4(i);
        if (J4 instanceof gr9) {
            gr9 gr9Var = (gr9) J4;
            if (i2 == 0) {
                gr9Var.w();
                return;
            }
            TL_iv.pageTableCell g = gr9Var.g(i2);
            if (g != null && (m = gr9Var.getGrid().m(g)) != null) {
                wob.d(g, m.a.getText());
            }
        }
    }

    public final boolean o2() {
        int[] M4 = M4();
        if (M4 == null) {
            return p2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (p2((jl0) this.t3.get(i))) {
                return true;
            }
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
                int M = (ol.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new mm9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2(jl0 jl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (jl0Var != null && (indexOf = (arrayList = this.t3).indexOf(jl0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            jl0 jl0Var2 = (jl0) arrayList.get(indexOf);
            if (jl0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = jl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !q2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((jl0) arrayList.get(indexOf - 1)).c < jl0Var2.c) {
                return false;
            }
            if (s3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (m47 m47Var : U3((jl0) arrayList.get(i))) {
                if (m47Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void p4(ml9 ml9Var) {
        if (ml9Var == null) {
            return;
        }
        ml9Var.d2 = this.r3;
        ml9Var.setInlineButtonContext(this.n3);
        ml9Var.setInlineButtonClickListener(new wm9(this));
    }

    public final boolean q2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size() && H3(((jl0) arrayList.get(i)).b) && ((jl0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tr9) {
                tr9 tr9Var = (tr9) childAt;
                tr9Var.f.m();
                tr9Var.h.m();
            } else if (childAt instanceof gr9) {
                gr9 gr9Var = (gr9) childAt;
                ir9 ir9Var = gr9Var.w;
                gr9Var.r.m();
                for (int i2 = 0; i2 < ir9Var.getChildCount(); i2++) {
                    View childAt2 = ir9Var.getChildAt(i2);
                    if (childAt2 instanceof jr9) {
                        ((jr9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof tk9) {
                ((tk9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof al9) {
                ((al9) childAt).getEditText().m();
            }
        }
    }

    public final int q4(int i) {
        Layout layout;
        View J4 = J4(i);
        if (!(J4 instanceof tr9) || (layout = ((tr9) J4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean r2() {
        int[] M4 = M4();
        if (M4 == null) {
            return s2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (s2((jl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void r3(boolean z) {
        ln9 ln9Var = this.v3;
        if (ln9Var != null) {
            if (z) {
                ln9Var.e(false);
            } else {
                ol.r(ln9Var.m0);
                ln9Var.t();
            }
        }
        if (z) {
            Y2();
        } else {
            q3();
        }
    }

    public final ml9 r4(int i) {
        View J4 = J4(i);
        if (J4 instanceof tr9) {
            return ((tr9) J4).getAuthorEditText();
        }
        return null;
    }

    public final boolean s2(jl0 jl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (jl0Var == null || (indexOf = (arrayList = this.t3).indexOf(jl0Var)) < 0 || jl0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((jl0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean s3(int i) {
        if (((jl0) this.t3.get(i)).c + 1 <= yg7.s1(this.n3).l4.j0.f() - 6) {
            return true;
        }
        return false;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(s87 s87Var) {
        this.q3 = s87Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        Z2(arrayList, dp9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((jl0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final boolean t2() {
        km9 km9Var = this.R3;
        if (km9Var != null) {
            if (km9Var.e || !km9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean t3(int i, boolean z, boolean z2) {
        boolean z3;
        jl0 jl0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                jl0 jl0Var2 = (jl0) arrayList.get(i);
                if (z) {
                    if (jl0Var2.c > 0) {
                        w2(i);
                        return true;
                    }
                } else if (jl0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = jl0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || q2(i)) && s3(i)) {
                        if (i > 0) {
                            jl0Var = (jl0) arrayList.get(i - 1);
                        } else {
                            jl0Var = null;
                        }
                        if (z3) {
                            jl0Var2.c = 1;
                            if (jl0Var != null && jl0Var.d > 0) {
                                i3 = 1;
                            }
                            jl0Var2.d = i3;
                            return true;
                        }
                        jl0Var2.c = jl0Var.c;
                        if (jl0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        jl0Var2.d = i2;
                        jl0Var2.e = false;
                        jl0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((jl0) arrayList.get(i - 1)).c >= jl0Var2.c)) && s3(i)) {
                    jl0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void u2(jl0 jl0Var, m47 m47Var) {
        vn9 vn9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (m47Var == null) {
            for (m47 m47Var2 : U3(jl0Var)) {
                bp9 bp9Var = (bp9) identityHashMap2.remove(m47Var2);
                if (bp9Var != null) {
                    bp9Var.b();
                }
                wo9 wo9Var = (wo9) identityHashMap.remove(m47Var2);
                if (wo9Var != null) {
                    wo9Var.a();
                }
            }
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(jl0Var);
            if (indexOf >= 0) {
                km9 km9Var = this.R3;
                if (km9Var != null) {
                    km9Var.d();
                }
                arrayList.remove(indexOf);
                this.g3.O(true);
                km9 km9Var2 = this.R3;
                if (km9Var2 != null) {
                    km9Var2.h();
                }
            }
            vn9Var.onContentChanged();
            return;
        }
        bp9 bp9Var2 = (bp9) identityHashMap2.remove(m47Var);
        if (bp9Var2 != null) {
            bp9Var2.b();
        }
        wo9 wo9Var2 = (wo9) identityHashMap.remove(m47Var);
        if (wo9Var2 != null) {
            wo9Var2.a();
        }
        km9 km9Var3 = this.R3;
        if (km9Var3 != null) {
            km9Var3.d();
        }
        y4(jl0Var, m47Var);
        km9 km9Var4 = this.R3;
        if (km9Var4 != null) {
            km9Var4.h();
        }
        vn9Var.onContentChanged();
    }

    public final void u3(boolean z) {
        jl0 G2;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i == i2) {
                G2 = (jl0) this.t3.get(i);
            } else {
                u4(i, i2, z);
                return;
            }
        } else {
            G2 = G2();
        }
        if (G2 != null) {
            c4(G2, z);
        }
    }

    public final boolean u4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                km9 km9Var = this.R3;
                if (km9Var != null) {
                    km9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (t3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    jl0 jl0Var = (jl0) arrayList.get(i);
                    if (jl0Var.c >= 1 && (i == 0 || ((jl0) arrayList.get(i - 1)).c < jl0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (t3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    A4();
                    if (findFocus() instanceof ml9) {
                        a2();
                    } else {
                        this.g3.O(false);
                    }
                    km9 km9Var2 = this.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final ml9 v2(int i) {
        View J4 = J4(i);
        if (J4 instanceof tk9) {
            return ((tk9) J4).getCaptionEditText();
        }
        return null;
    }

    public final void v3(jl0 jl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = jl0Var.k;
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
                jl0 jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
                jl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    jl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = xq9.b;
                bec L = bec.L(xq9.class);
                L.H = jl0Var2;
                L.I = this.n4;
                arrayList2.add(L);
                this.x4.add(jl0Var2);
            }
        }
    }

    public final void v4(jl0 jl0Var) {
        View J1 = J1(jl0Var);
        if (J1 instanceof uo9) {
            uo9 uo9Var = (uo9) J1;
            ArrayList arrayList = uo9Var.E;
            if (uo9Var.a != null) {
                uo9Var.p();
                if (uo9Var.a0 >= arrayList.size()) {
                    uo9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                uo9Var.q(false);
                uo9Var.requestLayout();
                uo9Var.invalidate();
            }
        }
    }

    public final void w2(int i) {
        jl0 jl0Var;
        int i2;
        ArrayList arrayList = this.t3;
        jl0 jl0Var2 = (jl0) arrayList.get(i);
        int i3 = jl0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            jl0Var2.c = i4;
            if (i4 == 0) {
                jl0Var2.d = 0;
                jl0Var2.e = false;
                jl0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (jl0Var = (jl0) arrayList.get(i)).c) > i3) {
                    jl0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void w3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.w3():void");
    }

    public final void w4() {
        post(new b92(this, (byte) 3));
    }

    public final tr9 x2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (!(m instanceof tr9)) {
            return null;
        }
        return (tr9) m;
    }

    public final void x3(defpackage.jl0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.x3(jl0):void");
    }

    public final void x4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            jl0 jl0Var = (jl0) arrayList.get(max);
            if (jl0Var.c > 0) {
                View J1 = J1(jl0Var);
                if (J1 instanceof tr9) {
                    ((tr9) J1).F();
                }
            }
        }
    }

    public final void y2() {
        J2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new km9(this.w4);
        I4();
        this.R3.j();
        vn9 vn9Var = this.p3;
        if (vn9Var != null) {
            vn9Var.L();
        }
    }

    public final void y4(jl0 jl0Var, m47 m47Var) {
        int i;
        if (jl0Var == null) {
            return;
        }
        if (E3(jl0Var.b)) {
            ArrayList j3 = j3(jl0Var.b);
            ArrayList arrayList = jl0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(m47Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                jl0Var.h.remove(i);
                if (j3 != null && i < j3.size()) {
                    j3.remove(i);
                }
            }
            if (jl0Var.h.isEmpty()) {
                z4(jl0Var);
                return;
            }
            int size = jl0Var.h.size();
            kfc kfcVar = this.g3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = jl0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) j3.get(0);
                jl0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                jl0Var.g = (m47) jl0Var.h.get(0);
                jl0Var.h = null;
                kfcVar.O(true);
                v4(jl0Var);
                return;
            }
            kfcVar.O(true);
            v4(jl0Var);
            return;
        }
        z4(jl0Var);
    }

    public final boolean z3() {
        int i;
        ln9 ln9Var = this.v3;
        if (ln9Var != null && ln9Var.w() && (i = ln9Var.p0) == ln9Var.s0 && i >= 0 && i < this.x4.size()) {
            return J4(i) instanceof tk9;
        }
        return false;
    }

    public final void z4(jl0 jl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(jl0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }
}
