package com.aicenter.church.dto;

import java.time.LocalDateTime;

/**
 * 교회 정보 DTO
 */
public class ChurchInfoDto {

    /** PK */
    private Long no;

    /** UUID */
    private String id;

    /** 섹션 타입 */
    private SectionType sectionType;

    /** 제목 */
    private String title;

    /** 내용 */
    private String content;

    /** 이름 (staff, greeting) */
    private String name;

    /** 직책 */
    private String position;

    /** 연혁 연도 */
    private Integer historyYear;

    /** 연혁 월 */
    private Integer historyMonth;

    /** 예배 시간 */
    private String worshipTime;

    /** 예배 장소 */
    private String location;

    /** 프로필 이미지 */
    private String imageUrl;

    /** 정렬 순서 */
    private Integer seq;

    /** 활성 여부 */
    private Boolean enabled;

    /** 등록일 */
    private LocalDateTime createdAt;

    /** 수정일 */
    private LocalDateTime updatedAt;

    public ChurchInfoDto() {}

    public Long getNo() { return no; }
    public void setNo(Long no) { this.no = no; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public SectionType getSectionType() { return sectionType; }
    public void setSectionType(SectionType sectionType) { this.sectionType = sectionType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Integer getHistoryYear() { return historyYear; }
    public void setHistoryYear(Integer historyYear) { this.historyYear = historyYear; }

    public Integer getHistoryMonth() { return historyMonth; }
    public void setHistoryMonth(Integer historyMonth) { this.historyMonth = historyMonth; }

    public String getWorshipTime() { return worshipTime; }
    public void setWorshipTime(String worshipTime) { this.worshipTime = worshipTime; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Integer getSeq() { return seq; }
    public void setSeq(Integer seq) { this.seq = seq; }

    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
