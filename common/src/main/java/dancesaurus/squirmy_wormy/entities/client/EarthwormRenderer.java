package dancesaurus.squirmy_wormy.entities.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dancesaurus.squirmy_wormy.SquirmyWormy;
import dancesaurus.squirmy_wormy.entities.Earthworm;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class EarthwormRenderer extends GeoEntityRenderer<Earthworm> {

	public EarthwormRenderer(EntityRendererProvider.Context context) {
		super(context, new DefaultedEntityGeoModel<>(new ResourceLocation(SquirmyWormy.MOD_ID, "earthworm")));
	}

	@Override
	public void render(
			@NotNull Earthworm entity,
			float entityYaw,
			float partialTick,
			@NotNull PoseStack poseStack,
			@NotNull MultiBufferSource bufferSource,
			int packedLight
	) {
		if (entity.isBaby()) {
			poseStack.scale(0.5f, 0.5f, 0.5f);
		} else {
			poseStack.scale(1f, 1f, 1f);
		}

		super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
	}
}

