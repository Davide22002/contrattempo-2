package it.contrattempo.client;

import it.contrattempo.entity.Tarlo;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TarloModel extends HierarchicalModel<Tarlo> {
    private final ModelPart base;

    public TarloModel(ModelPart base) { this.base = base; }

    public static LayerDefinition layer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("testa", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -4F, -5F, 8F, 8F, 6F).texOffs(28, 0).addBox(-4F, 0F, -8F, 2F, 2F, 3F).texOffs(38, 0).addBox(2F, 0F, -8F, 2F, 2F, 3F).texOffs(48, 0).addBox(-2F, -7F, -3F, 4F, 3F, 3F), PartPose.offset(0F, 20F, -6F));
        root.addOrReplaceChild("seg1", CubeListBuilder.create().texOffs(62, 0).addBox(-3F, -3F, -5F, 6F, 7F, 5F).texOffs(84, 0).addBox(-1F, -6F, -4F, 2F, 3F, 2F), PartPose.offset(0F, 20F, 0F));
        root.addOrReplaceChild("seg2", CubeListBuilder.create().texOffs(92, 0).addBox(-2.5F, -2F, -4F, 5F, 5F, 5F).texOffs(112, 0).addBox(-1F, -5F, -3F, 2F, 3F, 2F), PartPose.offset(0F, 21F, 4F));
        root.addOrReplaceChild("seg3", CubeListBuilder.create().texOffs(0, 14).addBox(-1.5F, -1F, -3F, 3F, 3F, 6F), PartPose.offset(0F, 22F, 8F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    private ModelPart part(String n) { return base.getChild(n); }

    @Override
    public ModelPart root() { return base; }

    @Override
    public void setupAnim(Tarlo e, float limb, float amount, float age, float yaw, float pitch) {
        part("testa").yRot = yaw * ((float) Math.PI / 180F);
        for (int i = 1; i <= 3; i++) part("seg" + i).x = Mth.sin(age * 0.35F - i) * i * 0.7F;
    }
}
