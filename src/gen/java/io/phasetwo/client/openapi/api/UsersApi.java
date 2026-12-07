package io.phasetwo.client.openapi.api;

import io.phasetwo.client.openapi.model.BulkResponseItem;
import io.phasetwo.client.openapi.model.MagicLinkRequest;
import io.phasetwo.client.openapi.model.MagicLinkResponse;
import io.phasetwo.client.openapi.model.OrganizationRepresentation;
import io.phasetwo.client.openapi.model.OrganizationRoleRepresentation;
import io.phasetwo.client.openapi.model.SwitchOrganizationRepresentation;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import java.util.List;

/** Represents a collection of functions to interact with the API endpoints. */
@Path("")
@jakarta.annotation.Generated(
    value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen",
    comments = "Generator version: 7.27.0")
public interface UsersApi {

  /**
   * @param realm realm name (not id!)
   * @param magicLinkRequest JSON body
   * @return Magic Link created
   * @return Malformed request
   * @return User or Client not found
   */
  @POST
  @Path("/{realm}/magic-link")
  @Consumes({"application/json"})
  @Produces({"application/json"})
  MagicLinkResponse createMagicLink(
      @PathParam("realm") String realm, MagicLinkRequest magicLinkRequest);

  /**
   * Get the currently active organization for the authenticated user
   *
   * @param realm realm name (not id!)
   * @return success
   * @return No active organization set
   */
  @GET
  @Path("/{realm}/users/active-organization")
  @Produces({"application/json"})
  OrganizationRepresentation getActiveOrganization(@PathParam("realm") String realm);

  /**
   * @param realm realm name (not id!)
   * @param userId user id
   * @param orgId organization id
   * @param organizationRoleRepresentation
   * @return Multi Status
   */
  @PUT
  @Path("/{realm}/users/{userId}/orgs/{orgId}/roles")
  @Consumes({"application/json"})
  @Produces({"application/json"})
  List<BulkResponseItem> grantUserRolesInOrganization(
      @PathParam("realm") String realm,
      @PathParam("userId") String userId,
      @PathParam("orgId") String orgId,
      List<OrganizationRoleRepresentation> organizationRoleRepresentation);

  /**
   * @param realm realm name (not id!)
   * @param userId user id
   * @return success
   */
  @GET
  @Path("/{realm}/users/{userId}/orgs")
  @Produces({"application/json"})
  List<OrganizationRepresentation> listUserOrganizations(
      @PathParam("realm") String realm, @PathParam("userId") String userId);

  /**
   * @param realm realm name (not id!)
   * @param userId user id
   * @param orgId organization id
   * @return success
   */
  @GET
  @Path("/{realm}/users/{userId}/orgs/{orgId}/roles")
  @Produces({"application/json"})
  List<OrganizationRoleRepresentation> listUserRolesInOrganization(
      @PathParam("realm") String realm,
      @PathParam("userId") String userId,
      @PathParam("orgId") String orgId);

  /**
   * @param realm realm name (not id!)
   * @param userId user id
   * @param orgId organization id
   * @param organizationRoleRepresentation
   * @return Multi Status
   */
  @PATCH
  @Path("/{realm}/users/{userId}/orgs/{orgId}/roles")
  @Consumes({"application/json"})
  @Produces({"application/json"})
  List<BulkResponseItem> revokeUserRolesInOrganization(
      @PathParam("realm") String realm,
      @PathParam("userId") String userId,
      @PathParam("orgId") String orgId,
      List<OrganizationRoleRepresentation> organizationRoleRepresentation);

  /**
   * Switch the active organization context for the authenticated user. Returning a token set from
   * this endpoint is deprecated: from the Keycloak 27 release it always returns 204, and clients
   * refresh their tokens through the token endpoint to pick up the new active organization. Call it
   * with `tokens=false` to get that behavior now.
   *
   * @param realm realm name (not id!)
   * @param switchOrganizationRepresentation
   * @param tokens When false, only switch the active organization and return 204 with no tokens.
   *     Defaults to true. Ignored (always 204) when the realm&#39;s
   *     &#x60;switchOrganizationTokensEnabled&#x60; setting is false.
   * @return Deprecated. Active organization switched. Returns a new token set issued on the
   *     caller's existing user session (same `sid`, no new session); clients should replace their
   *     stored tokens with these.
   * @return Active organization switched; no tokens returned. Returned when `tokens=false`, when
   *     the realm's `switchOrganizationTokensEnabled` setting is false, or when the caller's access
   *     token is DPoP-bound.
   * @return Malformed request body, or tokens were requested for an access token that is not tied
   *     to a user session (for example a service account).
   * @return User is not a member of this organization, or the caller's session has ended.
   * @return Organization not found
   */
  @PUT
  @Path("/{realm}/users/switch-organization")
  @Consumes({"application/json"})
  @Produces({"application/json"})
  Response switchActiveOrganization(
      @PathParam("realm") String realm,
      SwitchOrganizationRepresentation switchOrganizationRepresentation,
      @QueryParam("tokens") @DefaultValue("true") Boolean tokens);
}
