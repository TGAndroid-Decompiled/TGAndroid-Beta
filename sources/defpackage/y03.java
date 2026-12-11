package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.ProfilingResult;
import android.util.Log;
import android.view.View;
import j$.util.function.Consumer$CC;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import org.telegram.messenger.FilesMigrationService;
public final class y03 implements Consumer {
    public final byte a;
    public final Object b;
    public final Object c;

    public y03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void accept(Object obj) {
        int i;
        x69 x69Var;
        float f;
        float f2;
        float[] fArr;
        byte b = this.a;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((b13) obj3).g((String) obj2, (ProfilingResult) obj);
                return;
            case 1:
                FilesMigrationService filesMigrationService = (FilesMigrationService) obj3;
                Path path = (Path) obj;
                boolean z = FilesMigrationService.c;
                File file = new File((File) obj2, path.getFileName().toString());
                if (Files.isDirectory(path, new LinkOption[0])) {
                    filesMigrationService.c(path.toFile(), file);
                    return;
                }
                try {
                    Files.move(path, file.toPath(), new CopyOption[0]);
                } catch (Exception e) {
                    lf4.g(e, false);
                    try {
                        path.toFile().delete();
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                }
                filesMigrationService.b++;
                if (System.currentTimeMillis() > 20 || filesMigrationService.b >= filesMigrationService.a - 1) {
                    am.f3(new t23(filesMigrationService, filesMigrationService.b, (byte) 10));
                    return;
                }
                return;
            case 2:
                r79 r79Var = (r79) obj3;
                x69 x69Var2 = (x69) obj2;
                Canvas canvas = (Canvas) obj;
                y04 y04Var = r79Var.y;
                RectF rectF = y04Var.N;
                WeakHashMap weakHashMap = y04Var.O;
                Paint paint = y04Var.c;
                long currentTimeMillis = System.currentTimeMillis() - y04.g0;
                while (i2 < x69Var2.getChildCount()) {
                    View childAt = x69Var2.getChildAt(i2);
                    if ((childAt instanceof w69) && childAt.getVisibility() == 0) {
                        if (!weakHashMap.containsKey(childAt)) {
                            weakHashMap.put(childAt, Boolean.TRUE);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(am.M(10.0f));
                            f2 = 2.5f;
                            f = 10.0f;
                            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(788529151), null, new InsetDrawable((Drawable) gradientDrawable, (int) am.O(2.5f))));
                        } else {
                            f = 10.0f;
                            f2 = 2.5f;
                        }
                        String key = ((w69) childAt).getKey();
                        if (key != null && (fArr = (float[]) y04Var.n.get(key)) != null) {
                            float b2 = y04.b(fArr, currentTimeMillis);
                            if (b2 > 0.004f) {
                                float translationX = childAt.getTranslationX() + childAt.getLeft();
                                float translationY = childAt.getTranslationY() + childAt.getTop();
                                i = i2;
                                float O = (int) am.O(f2);
                                x69Var = x69Var2;
                                rectF.set(translationX + O, translationY + O, (translationX + childAt.getWidth()) - O, (translationY + childAt.getHeight()) - O);
                                if (!childAt.isPressed()) {
                                    paint.setColor(788529151);
                                    paint.setAlpha((int) (46.0f * b2));
                                    canvas.drawRoundRect(rectF, am.M(f), am.M(f), paint);
                                }
                                i2 = i + 1;
                                x69Var2 = x69Var;
                            }
                        }
                    }
                    i = i2;
                    x69Var = x69Var2;
                    i2 = i + 1;
                    x69Var2 = x69Var;
                }
                if (!r79Var.d.J.isEmpty()) {
                    r79Var.y.invalidate();
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                k23 k23Var = ((xha) obj3).b;
                s90 s90Var = new s90(new t90(((Integer) obj).intValue()));
                try {
                    k23.g.getClass();
                    k23.g(k23Var.b.b(str, "profiling-manager-info"), i23.a.k(s90Var));
                    return;
                } catch (IOException e3) {
                    Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str, e3);
                    return;
                }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        byte b = this.a;
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
