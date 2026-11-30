package defpackage;
public abstract class xz8 extends u91 implements kz5 {
    public final boolean a;

    public xz8(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz8.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final kz5 getReflected() {
        if (!this.a) {
            hz5 compute = compute();
            if (compute != this) {
                return (kz5) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        fhc.f("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final hz5 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xz8) {
            xz8 xz8Var = (xz8) obj;
            if (getOwner().equals(xz8Var.getOwner()) && getName().equals(xz8Var.getName()) && getSignature().equals(xz8Var.getSignature()) && xt5.a(getBoundReceiver(), xz8Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof kz5)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        hz5 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
