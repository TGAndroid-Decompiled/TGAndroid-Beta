package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class xu1 implements rk8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final ca7 c;

    public xu1(TL_iv.RichMessage richMessage, ArrayList arrayList, ca7 ca7Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = ca7Var;
    }

    @Override
    public final boolean a(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    TLRPC.Document b = yx.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                    if (b != null) {
                        return ca7.K4(b);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize x;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    TLRPC.Photo f = yx.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (x = gf4.x(f.sizes, am.a1(false), false, null, false)) != null) {
                        return yx.c(x);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = yx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return yx.c(b);
                }
            }
        }
        return null;
    }

    @Override
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = gf4.x(((TLRPC.Photo) d).sizes, am.a1(false), false, null, false);
        }
        return gf4.s(null, d);
    }

    @Override
    public final TLObject d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    return yx.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                }
                if (pageBlock instanceof TL_iv.pageBlockVideo) {
                    return yx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean e(int i) {
        return false;
    }

    @Override
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = gf4.x(((TLRPC.Photo) tLObject).sizes, am.a1(false), false, null, false);
            if (x != null) {
                int i = x.size;
                iArr[0] = i;
                if (i == 0) {
                    iArr[0] = -1;
                }
                return x;
            }
            iArr[0] = -1;
            return null;
        }
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.PhotoSize x2 = gf4.x(document.thumbs, 320, false, null, true);
            if (x2 == null) {
                x2 = gf4.x(document.thumbs, 90, false, null, false);
            }
            if (x2 != null) {
                int i2 = x2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return x2;
            }
            iArr[0] = -1;
        }
        return null;
    }

    @Override
    public final Object g() {
        return this.c;
    }

    @Override
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override
    public final List getAll() {
        return this.b;
    }

    @Override
    public final void h(TL_iv.PageBlock pageBlock) {
        us9 us9Var = this.c.y2;
        if (us9Var != null) {
            ArrayList arrayList = us9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    qr9 qr9Var = (qr9) arrayList.get(i);
                    if (qr9Var instanceof hs9) {
                        hs9 hs9Var = (hs9) qr9Var;
                        ArrayList arrayList2 = hs9Var.a0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((kr9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = hs9Var.n0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    hs9Var.n0 = null;
                                }
                                if (hs9Var.d0 != max || hs9Var.e0 != 0.0f) {
                                    hs9Var.d0 = max;
                                    hs9Var.e0 = 0.0f;
                                    hs9Var.f0 = false;
                                    hs9Var.g0 = false;
                                    View view = hs9Var.Y;
                                    if (view != null) {
                                        view.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        continue;
                    }
                }
            }
        }
    }

    @Override
    public final CharSequence i(int i) {
        return null;
    }

    @Override
    public final int j() {
        return this.b.size();
    }
}
