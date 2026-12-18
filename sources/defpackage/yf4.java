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
public final class yf4 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ag4 ag4Var;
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
        qy5 c;
        qy5 qy5Var;
        qy5 c2;
        int i;
        qy5 qy5Var2;
        cg4 cg4Var = (cg4) view;
        cg4Var.Q = z;
        Bitmap bitmap = null;
        if (qscVar instanceof ag4) {
            ag4Var = (ag4) qscVar;
        } else {
            ag4Var = null;
        }
        cg4Var.setHost(ag4Var);
        cg4Var.setScrimHidden(false);
        cg4Var.setAlpha(1.0f);
        cg4Var.setCollapse(0.0f);
        qz7 qz7Var = (qz7) zqcVar.H;
        bg4 bg4Var = (bg4) zqcVar.I;
        ImageReceiver imageReceiver = cg4Var.b;
        if (cg4Var.M == qz7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        cg4Var.M = qz7Var;
        cg4Var.N = bg4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = qz7Var.b;
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.j(qz7Var.a, qz7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = kj4.x(photo2.sizes, cm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = kj4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                qy5 i2 = qy5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    qy5Var2 = qy5.i(x, tL_sponsoredMessage.photo);
                } else {
                    qy5Var2 = null;
                }
                z3 = true;
                imageReceiver.Y(i2, "48_48", qy5Var2, "48_48_b", ld0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.f0(ld0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = cg4Var.c;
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
                photoSize2 = kj4.x(arrayList, cm.a1(false), false, null, false);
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
                cg4Var.O = f;
                BitmapDrawable i7 = py5.i(arrayList);
                TLRPC.PhotoSize x2 = kj4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = qy5.i(photoSize2, photo);
                } else {
                    c = qy5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = qy5.i(x2, photo);
                    } else {
                        c2 = qy5.c(x2, document);
                    }
                    qy5Var = c2;
                } else {
                    qy5Var = null;
                }
                imageReceiver2.Y(c, null, qy5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.f0(null);
                z4 = false;
            }
            cg4Var.P = z4;
            cg4Var.U = bitmap;
        }
        TextPaint textPaint = cg4Var.e;
        if (bg4Var.d) {
            typeface = cm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        qz7Var.getClass();
        cg4Var.d0 = new CharSequence[0];
        cg4Var.setContentDescription(bg4Var.c + ", " + qz7Var.c + ", " + qz7Var.d);
        cg4Var.p();
        cg4Var.requestLayout();
        cg4Var.invalidate();
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.H == zqcVar2.H && Objects.equals(zqcVar.I, zqcVar2.I) && zqcVar.j == zqcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new cg4(context, f6cVar);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }
}
