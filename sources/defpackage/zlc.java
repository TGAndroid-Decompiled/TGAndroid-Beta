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
public final class zlc extends qr2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public xlc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public zlc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.c = null;
        constantState.d = w;
        constantState.b = new wlc();
        this.c = constantState;
    }

    public static zlc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            zlc zlcVar = new zlc();
            ThreadLocal threadLocal = ml9.a;
            zlcVar.b = resources.getDrawable(i, theme);
            new ylc(((Drawable) zlcVar.b).getConstantState());
            return zlcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    zlc zlcVar2 = new zlc();
                    zlcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return zlcVar2;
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
                xlc xlcVar = this.c;
                Bitmap bitmap = xlcVar.f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != xlcVar.f.getHeight()) {
                    xlcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    xlcVar.k = true;
                }
                boolean z = this.h;
                xlc xlcVar2 = this.c;
                if (!z) {
                    xlcVar2.f.eraseColor(0);
                    Canvas canvas2 = new Canvas(xlcVar2.f);
                    wlc wlcVar = xlcVar2.b;
                    wlcVar.a(wlcVar.g, wlc.p, canvas2, min, min2);
                } else if (xlcVar2.k || xlcVar2.g != xlcVar2.c || xlcVar2.h != xlcVar2.d || xlcVar2.j != xlcVar2.e || xlcVar2.i != xlcVar2.b.getRootAlpha()) {
                    xlc xlcVar3 = this.c;
                    xlcVar3.f.eraseColor(0);
                    Canvas canvas3 = new Canvas(xlcVar3.f);
                    wlc wlcVar2 = xlcVar3.b;
                    wlcVar2.a(wlcVar2.g, wlc.p, canvas3, min, min2);
                    xlc xlcVar4 = this.c;
                    xlcVar4.g = xlcVar4.c;
                    xlcVar4.h = xlcVar4.d;
                    xlcVar4.i = xlcVar4.b.getRootAlpha();
                    xlcVar4.j = xlcVar4.e;
                    xlcVar4.k = false;
                }
                xlc xlcVar5 = this.c;
                if (xlcVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (xlcVar5.l == null) {
                        Paint paint2 = new Paint();
                        xlcVar5.l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    xlcVar5.l.setAlpha(xlcVar5.b.getRootAlpha());
                    xlcVar5.l.setColorFilter(colorFilter);
                    paint = xlcVar5.l;
                }
                canvas.drawBitmap(xlcVar5.f, (Rect) null, rect, paint);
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
            return new ylc(((Drawable) this.b).getConstantState());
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
        xlc xlcVar = this.c;
        xlcVar.b = new wlc();
        TypedArray d = abf.d(resources, theme, attributeSet, ze0.b);
        xlc xlcVar2 = this.c;
        wlc wlcVar = xlcVar2.b;
        if (!abf.c(xmlPullParser, "tintMode")) {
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
        xlcVar2.d = mode;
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
                    ThreadLocal threadLocal = uo2.a;
                    try {
                        colorStateList = uo2.a(resources2, resources2.getXml(resourceId), theme);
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
            xlcVar2.c = colorStateList2;
        }
        boolean z = xlcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        xlcVar2.e = z;
        float f = wlcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        wlcVar.j = f;
        float f2 = wlcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        wlcVar.k = f2;
        if (wlcVar.j > 0.0f) {
            if (f2 > 0.0f) {
                wlcVar.h = d.getDimension(3, wlcVar.h);
                float dimension = d.getDimension(2, wlcVar.i);
                wlcVar.i = dimension;
                if (wlcVar.h > 0.0f) {
                    if (dimension > 0.0f) {
                        float alpha = wlcVar.getAlpha();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                            alpha = d.getFloat(4, alpha);
                        }
                        wlcVar.setAlpha(alpha);
                        String string = d.getString(0);
                        if (string != null) {
                            wlcVar.m = string;
                            wlcVar.o.put(string, wlcVar);
                        }
                        d.recycle();
                        xlcVar.a = getChangingConfigurations();
                        xlcVar.k = true;
                        xlc xlcVar3 = this.c;
                        wlc wlcVar2 = xlcVar3.b;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        tlc tlcVar = wlcVar2.g;
                        ot otVar = wlcVar2.o;
                        arrayDeque.push(tlcVar);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z2 = true;
                        while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                            if (eventType == 2) {
                                String name = xmlPullParser.getName();
                                tlc tlcVar2 = (tlc) arrayDeque.peek();
                                i2 = depth;
                                if ("path".equals(name)) {
                                    ?? vlcVar = new vlc();
                                    vlcVar.e = 0.0f;
                                    vlcVar.g = 1.0f;
                                    vlcVar.h = 1.0f;
                                    vlcVar.i = 0.0f;
                                    vlcVar.j = 1.0f;
                                    vlcVar.k = 0.0f;
                                    Paint.Cap cap2 = Paint.Cap.BUTT;
                                    vlcVar.l = cap2;
                                    Paint.Join join2 = Paint.Join.MITER;
                                    vlcVar.m = join2;
                                    vlcVar.n = 4.0f;
                                    TypedArray d2 = abf.d(resources, theme, attributeSet, ze0.d);
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        String string2 = d2.getString(0);
                                        if (string2 != null) {
                                            vlcVar.b = string2;
                                        }
                                        String string3 = d2.getString(2);
                                        if (string3 != null) {
                                            vlcVar.a = o4f.c(string3);
                                        }
                                        vlcVar.f = abf.a(d2, xmlPullParser, theme, "fillColor", 1);
                                        float f3 = vlcVar.h;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                            f3 = d2.getFloat(12, f3);
                                        }
                                        vlcVar.h = f3;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null) {
                                            i5 = d2.getInt(8, -1);
                                        } else {
                                            i5 = -1;
                                        }
                                        Paint.Cap cap3 = vlcVar.l;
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
                                        vlcVar.l = cap;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null) {
                                            i6 = d2.getInt(9, -1);
                                        } else {
                                            i6 = -1;
                                        }
                                        Paint.Join join3 = vlcVar.m;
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
                                        vlcVar.m = join;
                                        float f4 = vlcVar.n;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                            f4 = d2.getFloat(10, f4);
                                        }
                                        vlcVar.n = f4;
                                        vlcVar.d = abf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                                        float f5 = vlcVar.g;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                            f5 = d2.getFloat(11, f5);
                                        }
                                        vlcVar.g = f5;
                                        float f6 = vlcVar.e;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                            f6 = d2.getFloat(4, f6);
                                        }
                                        vlcVar.e = f6;
                                        float f7 = vlcVar.j;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                            f7 = d2.getFloat(6, f7);
                                        }
                                        vlcVar.j = f7;
                                        float f8 = vlcVar.k;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                            f8 = d2.getFloat(7, f8);
                                        }
                                        vlcVar.k = f8;
                                        float f9 = vlcVar.i;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                            f9 = d2.getFloat(5, f9);
                                        }
                                        vlcVar.i = f9;
                                        int i9 = vlcVar.c;
                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                            i9 = d2.getInt(13, i9);
                                        }
                                        vlcVar.c = i9;
                                    }
                                    d2.recycle();
                                    tlcVar2.b.add(vlcVar);
                                    if (vlcVar.getPathName() != null) {
                                        otVar.put(vlcVar.getPathName(), vlcVar);
                                    }
                                    xlcVar3.a = xlcVar3.a;
                                    z2 = false;
                                } else if ("clip-path".equals(name)) {
                                    vlc vlcVar2 = new vlc();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray d3 = abf.d(resources, theme, attributeSet, ze0.e);
                                        String string4 = d3.getString(0);
                                        if (string4 != null) {
                                            vlcVar2.b = string4;
                                        }
                                        String string5 = d3.getString(1);
                                        if (string5 != null) {
                                            vlcVar2.a = o4f.c(string5);
                                        }
                                        if (!abf.c(xmlPullParser, "fillType")) {
                                            i4 = 0;
                                        } else {
                                            i4 = d3.getInt(2, 0);
                                        }
                                        vlcVar2.c = i4;
                                        d3.recycle();
                                    }
                                    tlcVar2.b.add(vlcVar2);
                                    if (vlcVar2.getPathName() != null) {
                                        otVar.put(vlcVar2.getPathName(), vlcVar2);
                                    }
                                    xlcVar3.a = xlcVar3.a;
                                } else if ("group".equals(name)) {
                                    tlc tlcVar3 = new tlc();
                                    TypedArray d4 = abf.d(resources, theme, attributeSet, ze0.c);
                                    float f10 = tlcVar3.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                                        f10 = d4.getFloat(5, f10);
                                    }
                                    tlcVar3.c = f10;
                                    tlcVar3.d = d4.getFloat(1, tlcVar3.d);
                                    tlcVar3.e = d4.getFloat(2, tlcVar3.e);
                                    float f11 = tlcVar3.f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f11 = d4.getFloat(3, f11);
                                    }
                                    tlcVar3.f = f11;
                                    float f12 = tlcVar3.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f12 = d4.getFloat(4, f12);
                                    }
                                    tlcVar3.g = f12;
                                    float f13 = tlcVar3.h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f13 = d4.getFloat(6, f13);
                                    }
                                    tlcVar3.h = f13;
                                    float f14 = tlcVar3.i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f14 = d4.getFloat(7, f14);
                                    }
                                    tlcVar3.i = f14;
                                    String string6 = d4.getString(0);
                                    if (string6 != null) {
                                        tlcVar3.k = string6;
                                    }
                                    tlcVar3.c();
                                    d4.recycle();
                                    tlcVar2.b.add(tlcVar3);
                                    arrayDeque.push(tlcVar3);
                                    if (tlcVar3.getGroupName() != null) {
                                        otVar.put(tlcVar3.getGroupName(), tlcVar3);
                                    }
                                    xlcVar3.a = xlcVar3.a;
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
                            this.d = d(xlcVar.c, xlcVar.d);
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
            xlc xlcVar = this.c;
            if (xlcVar != null) {
                wlc wlcVar = xlcVar.b;
                Boolean bool = wlcVar.n;
                if (bool == null) {
                    bool = Boolean.valueOf(wlcVar.g.a());
                    wlcVar.n = bool;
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
            xlc xlcVar = this.c;
            ?? constantState = new Drawable.ConstantState();
            constantState.c = null;
            constantState.d = w;
            if (xlcVar != null) {
                constantState.a = xlcVar.a;
                wlc wlcVar = new wlc(xlcVar.b);
                constantState.b = wlcVar;
                if (xlcVar.b.e != null) {
                    wlcVar.e = new Paint(xlcVar.b.e);
                }
                if (xlcVar.b.d != null) {
                    constantState.b.d = new Paint(xlcVar.b.d);
                }
                constantState.c = xlcVar.c;
                constantState.d = xlcVar.d;
                constantState.e = xlcVar.e;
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
        xlc xlcVar = this.c;
        ColorStateList colorStateList = xlcVar.c;
        if (colorStateList != null && (mode = xlcVar.d) != null) {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        wlc wlcVar = xlcVar.b;
        Boolean bool = wlcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wlcVar.g.a());
            wlcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = xlcVar.b.g.b(iArr);
            xlcVar.k |= b;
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
        xlc xlcVar = this.c;
        if (xlcVar.c != colorStateList) {
            xlcVar.c = colorStateList;
            this.d = d(colorStateList, xlcVar.d);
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
        xlc xlcVar = this.c;
        if (xlcVar.d != mode) {
            xlcVar.d = mode;
            this.d = d(xlcVar.c, mode);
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

    public zlc(xlc xlcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = xlcVar;
        this.d = d(xlcVar.c, xlcVar.d);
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
