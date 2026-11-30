package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class y94 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        aa4 aa4Var;
        boolean z2;
        Typeface typeface;
        TLRPC.PhotoSize photoSize;
        boolean z3;
        TLRPC.Document document;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.PhotoSize photoSize2;
        boolean z4;
        float f;
        mp5 c;
        mp5 mp5Var;
        mp5 c2;
        int i;
        mp5 mp5Var2;
        ca4 ca4Var = (ca4) view;
        ca4Var.N = z;
        Bitmap bitmap = null;
        if (odcVar instanceof aa4) {
            aa4Var = (aa4) odcVar;
        } else {
            aa4Var = null;
        }
        ca4Var.setHost(aa4Var);
        ca4Var.setScrimHidden(false);
        ca4Var.setAlpha(1.0f);
        ca4Var.setCollapse(0.0f);
        fp7 fp7Var = (fp7) accVar.H;
        ba4 ba4Var = (ba4) accVar.I;
        ImageReceiver imageReceiver = ca4Var.b;
        if (ca4Var.J == fp7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ca4Var.J = fp7Var;
        ca4Var.K = ba4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = fp7Var.b;
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.j(fp7Var.a, fp7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = zc4.x(photo2.sizes, hl.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = zc4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                mp5 i2 = mp5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    mp5Var2 = mp5.i(x, tL_sponsoredMessage.photo);
                } else {
                    mp5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", mp5Var2, "48_48_b", rb0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(rb0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = ca4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            if (photo != null) {
                arrayList = photo.sizes;
            } else if (document != null) {
                arrayList = document.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize2 = zc4.x(arrayList, hl.Z0(false), false, null, false);
            } else {
                photoSize2 = null;
            }
            if (photoSize2 != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                int i3 = photoSize2.w;
                int i4 = photoSize2.h;
                if (document != null) {
                    ArrayList<TLRPC.DocumentAttribute> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i5);
                        i5++;
                        TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                        if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                            int i6 = documentAttribute2.w;
                            if (i6 > 0 && (i = documentAttribute2.h) > 0) {
                                i4 = i;
                                i3 = i6;
                            }
                        }
                    }
                }
                if (i3 > 0 && i4 > 0) {
                    f = i3 / i4;
                } else {
                    f = 1.5f;
                }
                ca4Var.L = f;
                BitmapDrawable i7 = lp5.i(arrayList);
                TLRPC.PhotoSize x2 = zc4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = mp5.i(photoSize2, photo);
                } else {
                    c = mp5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = mp5.i(x2, photo);
                    } else {
                        c2 = mp5.c(x2, document);
                    }
                    mp5Var = c2;
                } else {
                    mp5Var = null;
                }
                imageReceiver2.Z(c, null, mp5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            ca4Var.M = z4;
            ca4Var.R = bitmap;
        }
        TextPaint textPaint = ca4Var.e;
        if (ba4Var.d) {
            typeface = hl.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        fp7Var.getClass();
        ca4Var.a0 = new CharSequence[0];
        ca4Var.setContentDescription(ba4Var.c + ", " + fp7Var.c + ", " + fp7Var.d);
        ca4Var.p();
        ca4Var.requestLayout();
        ca4Var.invalidate();
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.H == accVar2.H && Objects.equals(accVar.I, accVar2.I) && accVar.j == accVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ca4(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }
}
