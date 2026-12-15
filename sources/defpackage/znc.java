package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
public final class znc extends cs2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public xnc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public znc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new wnc();
        this.c = constantState;
    }

    public static znc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            znc zncVar = new znc();
            ThreadLocal threadLocal = sm9.a;
            zncVar.b = resources.getDrawable(i, theme);
            new ync(((Drawable) zncVar.b).getConstantState());
            return zncVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    znc zncVar2 = new znc();
                    zncVar2.inflate(resources, xml, asAttributeSet, theme);
                    return zncVar2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.canApplyTheme();
            return false;
        }
        return false;
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.s;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.e;
            if (colorFilter == null) {
                colorFilter = this.d;
            }
            Matrix matrix = this.r;
            canvas.getMatrix(matrix);
            float[] fArr = this.n;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (rect.width() * abs));
            int min2 = Math.min(2048, (int) (rect.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(rect.left, rect.top);
                if (isAutoMirrored() && getLayoutDirection() == 1) {
                    canvas.translate(rect.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                xnc xncVar = this.c;
                Bitmap bitmap = xncVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != xncVar.f.getHeight()) {
                    xncVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    xncVar.k = true;
                }
                boolean z = this.h;
                xnc xncVar2 = this.c;
                if (!z) {
                    xncVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(xncVar2.f);
                    wnc wncVar = xncVar2.b;
                    wncVar.a(wncVar.g, wnc.p, canvas2, min, min2);
                } else if (xncVar2.k || xncVar2.g != xncVar2.c || xncVar2.h != xncVar2.d || xncVar2.j != xncVar2.e || xncVar2.i != xncVar2.b.getRootAlpha()) {
                    xnc xncVar3 = this.c;
                    xncVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(xncVar3.f);
                    wnc wncVar2 = xncVar3.b;
                    wncVar2.a(wncVar2.g, wnc.p, canvas3, min, min2);
                    xnc xncVar4 = this.c;
                    xncVar4.g = xncVar4.c;
                    xncVar4.h = xncVar4.d;
                    xncVar4.i = xncVar4.b.getRootAlpha();
                    xncVar4.j = xncVar4.e;
                    xncVar4.k = false;
                }
                xnc xncVar5 = this.c;
                if (xncVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (xncVar5.l == null) {
                        Paint paint2 = new Paint();
                        xncVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    xncVar5.l.setAlpha(xncVar5.b.getRootAlpha());
                    xncVar5.l.setColorFilter(colorFilter);
                    paint = xncVar5.l;
                }
                canvas.drawBitmap(xncVar5.f, (Rect) null, rect, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.c.b.getRootAlpha();
    }

    @Override
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.e;
    }

    @Override
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.b) != null && Build.VERSION.SDK_INT >= 24) {
            return new ync(((Drawable) this.b).getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.c.b.i;
    }

    @Override
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.c.b.h;
    }

    @Override
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Paint.Cap cap;
        int i6;
        Paint.Join join;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        xnc xncVar = this.c;
        xncVar.b = new wnc();
        TypedArray d = ddf.d(resources, theme, attributeSet, af0.b);
        xnc xncVar2 = this.c;
        wnc wncVar = xncVar2.b;
        if (!ddf.c(xmlPullParser, "tintMode")) {
            i = -1;
        } else {
            i = d.getInt(6, -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            mode = PorterDuff.Mode.MULTIPLY;
                            break;
                        case 15:
                            mode = PorterDuff.Mode.SCREEN;
                            break;
                        case 16:
                            mode = PorterDuff.Mode.ADD;
                            break;
                    }
                } else {
                    mode = PorterDuff.Mode.SRC_ATOP;
                }
            }
        } else {
            mode = PorterDuff.Mode.SRC_OVER;
        }
        xncVar2.d = mode;
        ColorStateList colorStateList = null;
        int i7 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 != 2) {
                if (i8 >= 28 && i8 <= 31) {
                    colorStateList = ColorStateList.valueOf(typedValue.data);
                } else {
                    Resources resources2 = d.getResources();
                    int resourceId = d.getResourceId(1, 0);
                    ThreadLocal threadLocal = gp2.a;
                    try {
                        colorStateList = gp2.a(resources2, resources2.getXml(resourceId), theme);
                    } catch (Exception e) {
                        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                    }
                }
            } else {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            xncVar2.c = colorStateList2;
        }
        boolean z = xncVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        xncVar2.e = z;
        float f = wncVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        wncVar.j = f;
        float f2 = wncVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        wncVar.k = f2;
        if (wncVar.j > 0.0f) {
            if (f2 > 0.0f) {
                wncVar.h = d.getDimension(3, wncVar.h);
                float dimension = d.getDimension(2, wncVar.i);
                wncVar.i = dimension;
                if (wncVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = wncVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        wncVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            wncVar.m = string;
                            wncVar.o.put(string, wncVar);
                        }
                        d.recycle();
                        xncVar.a = getChangingConfigurations();
                        xncVar.k = true;
                        xnc xncVar3 = this.c;
                        wnc wncVar2 = xncVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        tnc tncVar = wncVar2.g;
                        pt ptVar = wncVar2.o;
                        arrayDeque.push(tncVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                tnc tncVar2 = (tnc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? vncVar = new vnc();
                                    vncVar.e = 0.0f;
                                    vncVar.g = 1.0f;
                                    vncVar.h = 1.0f;
                                    vncVar.i = 0.0f;
                                    vncVar.j = 1.0f;
                                    vncVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    vncVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    vncVar.m = join2;
                                    vncVar.n = 4.0f;
                                    TypedArray d2 = ddf.d(resources, theme, attributeSet, af0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            vncVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            vncVar.a = v6f.c(string3);
                                        }
                                        vncVar.f = ddf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = vncVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        vncVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = vncVar.l;
                                        if (i5 != 0) {
                                            if (i5 != 1) {
                                                if (i5 != 2) {
                                                    cap = cap3;
                                                } else {
                                                    cap = Paint.Cap.SQUARE;
                                                }
                                            } else {
                                                cap = Paint.Cap.ROUND;
                                            }
                                        } else {
                                            cap = cap2;
                                        }
                                        vncVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = vncVar.m;
                                        if (i6 != 0) {
                                            if (i6 != 1) {
                                                if (i6 != 2) {
                                                    join = join3;
                                                } else {
                                                    join = Paint.Join.BEVEL;
                                                }
                                            } else {
                                                join = Paint.Join.ROUND;
                                            }
                                        } else {
                                            join = join2;
                                        }
                                        vncVar.m = join;
                                        float f4 = vncVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        vncVar.n = f4;
                                        vncVar.d = ddf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = vncVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        vncVar.g = f5;
                                        float f6 = vncVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        vncVar.e = f6;
                                        float f7 = vncVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        vncVar.j = f7;
                                        float f8 = vncVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        vncVar.k = f8;
                                        float f9 = vncVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        vncVar.i = f9;
                                        int i9 = vncVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        vncVar.c = i9;
                                    }
                                    d2.recycle();
                                    tncVar2.b.add(vncVar);
                                    if (vncVar.getPathName() != null) {
                                        ptVar.put(vncVar.getPathName(), vncVar);
                                    }
                                    xncVar3.a = xncVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    vnc vncVar2 = new vnc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = ddf.d(resources, theme, attributeSet, af0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            vncVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            vncVar2.a = v6f.c(string5);
                                        }
                                        if (!ddf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        vncVar2.c = i4;
                                        d3.recycle();
                                    }
                                    tncVar2.b.add(vncVar2);
                                    if (vncVar2.getPathName() != null) {
                                        ptVar.put(vncVar2.getPathName(), vncVar2);
                                    }
                                    xncVar3.a = xncVar3.a;
                                } else if ("group".equals(name)) {
                                    tnc tncVar3 = new tnc();
                                    TypedArray d4 = ddf.d(resources, theme, attributeSet, af0.c);
                                    float f10 = tncVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    tncVar3.c = f10;
                                    tncVar3.d = d4.getFloat(1, tncVar3.d);
                                    tncVar3.e = d4.getFloat(2, tncVar3.e);
                                    float f11 = tncVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    tncVar3.f = f11;
                                    float f12 = tncVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    tncVar3.g = f12;
                                    float f13 = tncVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    tncVar3.h = f13;
                                    float f14 = tncVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    tncVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        tncVar3.k = string6;
                                    }
                                    tncVar3.c();
                                    d4.recycle();
                                    tncVar2.b.add(tncVar3);
                                    arrayDeque.push(tncVar3);
                                    if (tncVar3.getGroupName() != null) {
                                        ptVar.put(tncVar3.getGroupName(), tncVar3);
                                    }
                                    xncVar3.a = xncVar3.a;
                                }
                                i3 = 1;
                            } else {
                                i2 = depth;
                                i3 = 1;
                                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                                    arrayDeque.pop();
                                }
                            }
                            eventType = xmlPullParser.next();
                            i7 = i3;
                            depth = i2;
                        }
                        if (!z2) {
                            this.d = d(xncVar.c, xncVar.d);
                            return;
                        }
                        throw new XmlPullParserException("no path defined");
                    }
                    throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
                }
                throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
            }
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    }

    @Override
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.c.e;
    }

    @Override
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            xnc xncVar = this.c;
            if (xncVar != null) {
                wnc wncVar = xncVar.b;
                Boolean bool = wncVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(wncVar.g.a());
                    wncVar.n = bool;
                }
                if (!bool.booleanValue()) {
                    ColorStateList colorStateList = this.c.c;
                    if (colorStateList == null || !colorStateList.isStateful()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            xnc xncVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (xncVar != null) {
                constantState.a = xncVar.a;
                wnc wncVar = new wnc(xncVar.b);
                constantState.b = wncVar;
                if (xncVar.b.e != null) {
                    wncVar.e = new Paint(xncVar.b.e);
                }
                if (xncVar.b.d != null) {
                    constantState.b.d = new Paint(xncVar.b.d);
                }
                constantState.c = xncVar.c;
                constantState.d = xncVar.d;
                constantState.e = xncVar.e;
            }
            this.c = constantState;
            this.f = true;
        }
        return this;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        xnc xncVar = this.c;
        ColorStateList colorStateList = xncVar.c;
        if (colorStateList != null && (mode = xncVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        wnc wncVar = xncVar.b;
        Boolean bool = wncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wncVar.g.a());
            wncVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = xncVar.b.g.b(iArr);
            xncVar.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override
    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.c.e = z;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.e = colorFilter;
        invalidateSelf();
    }

    @Override
    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        xnc xncVar = this.c;
        if (xncVar.c != colorStateList) {
            xncVar.c = colorStateList;
            this.d = d(colorStateList, xncVar.d);
            invalidateSelf();
        }
    }

    @Override
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        xnc xncVar = this.c;
        if (xncVar.d != mode) {
            xncVar.d = mode;
            this.d = d(xncVar.c, mode);
            invalidateSelf();
        }
    }

    @Override
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    @Override
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public znc(xnc xncVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = xncVar;
        this.d = d(xncVar.c, xncVar.d);
    }

    @Override
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
